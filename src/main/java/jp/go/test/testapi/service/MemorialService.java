package jp.go.test.testapi.service;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.go.test.testapi.bean.DeleteJsonBean;
import jp.go.test.testapi.bean.MemorialListJsonBean;
import jp.go.test.testapi.bean.PreviewJsonBean;
import jp.go.test.testapi.bean.baken.Baken;
import jp.go.test.testapi.bean.baken.BakenFormat1;
import jp.go.test.testapi.bean.baken.BakenFormat2;
import jp.go.test.testapi.bean.baken.BakenFormat3;
import jp.go.test.testapi.bean.baken.BakenFormat4;
import jp.go.test.testapi.bean.baken.BakenFormat5;
import jp.go.test.testapi.bean.baken.BakenFormat6;
import jp.go.test.testapi.bean.baken.BakenFormat7;
import jp.go.test.testapi.bean.baken.BakenFormat8;
import jp.go.test.testapi.bean.baken.BakenFormat9;
import jp.go.test.testapi.bean.baken.BetBean;
import jp.go.test.testapi.config.ConfigCache;
import jp.go.test.testapi.dto.MemorialDto;
import jp.go.test.testapi.dto.W01Dto;
import jp.go.test.testapi.dto.W02Dto;
import jp.go.test.testapi.mapper.MemorialMapper;

@Service
public class MemorialService {

	Logger logger = LoggerFactory.getLogger(MemorialService.class);

	@Autowired
	MemorialMapper memorialMapper;

	@Autowired
	ConfigCache configCache;

	BakenFactory factory = new BakenFactory();
	SimpleDateFormat ft = new SimpleDateFormat("yyyyMMddHHmm");

	public List<MemorialListJsonBean> getList(String userId) {
		String userId40 = (userId + "                                        ").substring(0, 40);
		return memorialMapper.select(userId40, null).stream()
				.map(e -> {
					MemorialListJsonBean bean = new MemorialListJsonBean();
					bean.setUserId(e.getUserid());
					bean.setMemorialId(e.getNum());
					bean.setDate(e.getKaisaiymd());
					bean.setPlace(e.getC05jyonm2());
					bean.setRaceNo(e.getRacenum());
					bean.setName(e.getRacename());
					bean.setGrade(e.getGrdname());
					return bean;
				}).collect(Collectors.toList());
	}

	protected String encode(byte[] image) {
		return Base64.getEncoder().encodeToString(image);
	}

	public PreviewJsonBean regist(String userId, String qrCode) {
		String userId40 = (userId + "                                        ").substring(0, 40);
		Baken baken = factory.getBaken(qrCode);
		baken.setConfigCache(configCache);

		String[] digits = qrCode.substring(0, 186).split("(?<=\\G.{1})");
		int checkInt = Stream.of(digits).mapToInt(e -> {
			return Integer.parseInt(e.matches("[0-9]") ? e : "0");
		}).sum();
		try {
			if (Integer.parseInt(qrCode.substring(186)) != checkInt) {
				// System.out.println("[NG] This QR code cannot be registered. SUM : CHECK CODE = " + checkInt + ":"
				// + qrCode.substring(186));
				PreviewJsonBean json = new PreviewJsonBean();
				json.setStatus("NG");
				json.setCouse("This QR code cannot be registered.");
				return json;
			}
		} catch (Exception e) {
			PreviewJsonBean json = new PreviewJsonBean();
			// System.out.println("[NG] This QR code cannot be registered. " + e.getMessage());
			json.setStatus("NG");
			json.setCouse("This QR code cannot be registered.");
			return json;
		}

		String nextVal = memorialMapper.getCurrentMax(userId40);
		MemorialDto dto = baken.getDto();
		dto.setUserid(userId);
		dto.setNum(nextVal);
		W01Dto w01 = memorialMapper.getW01(dto.getJocode().substring(0, 2), "20" + dto.getNen(), dto.getKai(),
				dto.getHi(), dto.getRacenum());
		if (w01 == null) {
			PreviewJsonBean json = new PreviewJsonBean();
			// System.out.println("[NG] This QR code cannot be registered. W01 NOT FOUND");
			json.setStatus("NG");
			json.setCouse("This QR code cannot be registered.");
			return json;
		}

		Long w1142 = memorialMapper.getW1142(w01.getW01keyjyocod(), w01.getW01keynen(), w01.getW01keykai(),
				w01.getW01keyday(), w01.getW01keyrcenum(), w01.getW01gpp());

		if (w1142 > 0) {
			PreviewJsonBean json = new PreviewJsonBean();
			// System.out.println("[NG] This QR code cannot be registered. W1142 EXISTS");
			json.setStatus("NG");
			json.setCouse("This QR code cannot be registered.");
			return json;
		}

		dto.setKaisaiymd(w01.getW01keynen() + w01.getW01gpp());
		dto.setRacename(w01.getW01torrykp0c());
		dto.setKaisu(w01.getW01torksu());
		dto.setGrd(w01.getW01grd());
		String grd = "";
		switch (w01.getW01grd()) {
			case "A":
			case "B":
			case "C":
				switch (w01.getW01grd()) {
					case "A":
						grd = "GⅠ";
						break;
					case "B":
						grd = "GⅡ";
						break;
					case "C":
						grd = "GⅢ";
						break;
				}
				if ("18".equals(w01.getW01racclc()) || "19".equals(w01.getW01racclc())) {
					grd = "Jump " + grd;
				} else if (w01.getT06tornum() == null && w01.getW01keynen().compareTo("2007") >= 0) {
					switch (w01.getW01grd()) {
						case "A":
							grd = "JpnⅠ";
							break;
						case "B":
							grd = "JpnⅡ";
							break;
						case "C":
							grd = "JpnⅢ";
							break;
					}
				}
				break;
			case "D":
				grd = "Stakes Race";
				break;
			case "L":
				grd = "L";
				break;
			default:
				break;
		}

		dto.setGrdname(grd);

		IntStream.range(0, baken.getBetsList().size()).forEach(i -> {
			BetBean bet = baken.getBetsList().get(i);
			W02Dto w02 = memorialMapper.getW02(w01.getW01keyjyocod(), w01.getW01keynen(), w01.getW01keykai(),
					w01.getW01keyday(), w01.getW01keyrcenum(), bet.getNo_1());
			if (w02 == null) {
				return;
			}

			bet.setName(w02.getW02rahbna());
			dto.setUmaname(w02.getW02rahbna(), i);
			dto.setSikibetsu(bet.getShikibetsu(), i);
			dto.setUmanum(bet.getNo_1(), i);
		});

		memorialMapper.save(dto);

		byte[] image = baken.getImage();
		PreviewJsonBean json = new PreviewJsonBean();
		json.setMemorialId(nextVal);
		json.setImage(this.encode(image));
		json.setRegDate(ft.format(new Date()));
		return json;
	}

	public DeleteJsonBean delete(String userId, String memorialId) {
		String userId40 = (userId + "                                        ").substring(0, 40);
		memorialMapper.deleteLogical(userId40, memorialId);

		DeleteJsonBean json = new DeleteJsonBean();
		json.setStatus("OK");
		return json;
	}

	public List<MemorialListJsonBean> deleteSelected(String userId, String memorialIds) {
		String userId40 = (userId + "                                        ").substring(0, 40);
		String[] memorialIdArray = StringUtils.split(memorialIds, "_");
		Arrays.asList(memorialIdArray).forEach(e -> {
			memorialMapper.deleteLogical(userId40, e);
		});
		// memorialMapper.deleteLogicalMulti(userId40, memorialIdArray);
		return getList(userId);
	}

	public PreviewJsonBean view(String userId, String memorialId) {
		String userId40 = (userId + "                                        ").substring(0, 40);
		PreviewJsonBean json = new PreviewJsonBean();
		json.setMemorialId(memorialId);

		MemorialDto dto = memorialMapper.select(userId40, memorialId).stream().findFirst().orElse(null);
		if (dto != null) {
			Baken baken = factory.getBaken(dto);
			baken.setConfigCache(configCache);
			byte[] image = baken.getImage();
			json.setImage(this.encode(image));
			json.setRegDate(dto.getMkymdhhmm());
		}
		return json;
	}

	private class BakenFactory {
		private Baken getBaken(String qrData) {
			return getBakenInstance(qrData);
		}

		private Baken getBaken(MemorialDto dto) {
			return getBakenInstance(dto);
		}

		private Baken getBakenInstance(MemorialDto dto) {
			String[] key = { dto.getSyubetsu(), dto.getKensyucode() };
			Baken baken = this.getBakenInstance(key);
			baken.setDto(dto);
			return baken;
		}

		private Baken getBakenInstance(String qrData) {
			Baken baken = this.getBakenInstance(getKey(qrData));
			baken.setQrCode(qrData);
			return baken;

		}

		private String[] getKey(String qrData) {
			String[] ret = new String[2];
			ret[0] = qrData.substring(0, 1);
			ret[1] = qrData.substring(14, 15);
			return ret;
		}

		private Baken getBakenInstance(String[] key) {
			Baken baken = null;
			switch (key[0]) {
				case "1":
					// 1 0 Regular betting ticket (Format 1)
					// 1 1 Box betting ticket (Format 2)
					// 1 2 Nagashi betting ticket (Format 3)
					switch (key[1]) {
						case "0":
							baken = new BakenFormat1();
							break;
						case "1":
							baken = new BakenFormat2();
							break;
						case "2":
							baken = new BakenFormat3();
							break;
					}
					break;
				case "2":
					break;
				case "3":
					// 3 0 Regular betting ticket (Format 4)
					// 3 1 Box betting ticket (Format 5)
					// 3 2 Nagashi betting ticket (Format 6)
					switch (key[1]) {
						case "0":
							baken = new BakenFormat4();
							break;
						case "1":
							baken = new BakenFormat5();
							break;
						case "2":
							baken = new BakenFormat6();
							break;
					}
					break;
				case "4":
					// 4 1 Box betting ticket (Format 7)
					// 4 2 Flow/Nagashi betting ticket (Format 6)
					switch (key[1]) {
						case "1":
							baken = new BakenFormat7();
							break;
						case "2":
							baken = new BakenFormat6();
							break;
					}
					break;
				case "5":
					// 5 0 Regular betting ticket (Format 4)
					// 5 1 Box betting ticket (Format 7)
					// 5 2 Flow/Nagashi betting ticket (Format 6)
					// 5 3 Convenience
					// 5 4 GOOD-LUCK betting ticket
					// 5 5 Support betting ticket
					switch (key[1]) {
						case "0":
							baken = new BakenFormat4();
							break;
						case "1":
							baken = new BakenFormat7();
							break;
						case "2":
							baken = new BakenFormat6();
							break;
						case "3":
							baken = new BakenFormat9();
							break;
						case "4":
							baken = new BakenFormat8();
							break;
						case "5":
							baken = new BakenFormat1();
							break;
					}
					break;
			}
			baken.setConfigCache(configCache);
			return baken;

		}
	}

}
