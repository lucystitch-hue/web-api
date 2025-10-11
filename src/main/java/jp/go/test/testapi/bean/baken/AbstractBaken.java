package jp.go.test.testapi.bean.baken;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import jp.go.test.testapi.config.ConfigCache;
import jp.go.test.testapi.dto.MemorialDto;
import jp.go.test.testapi.image.layout.BakenImage;

public abstract class AbstractBaken {
	
	ConfigCache configCache;
	
	public void setConfigCache(ConfigCache configCache) {
		this.configCache = configCache;
	}

	//	Type
	String kinds;
	//	Place code
	String placeCd;
	//	Holding division
	String division;
	//	Year
	String year;
	//	Round
	String times;
	//	Daily
	String daily;
	//	Race
	String raceNo;
	//	Ticket type
	String denomination;
	//	Ticket issue serial number
	String sequence;
	//	SC
	String sc;
	//	CPU serial number
	String cpuSequence;
	//	Ticket face check code
	String checkCd;
	
	MemorialDto dto;
	
	String detail;
	

	String OriginalQrCode;
	List<BetBean> bets = new ArrayList<>();
//	protected abstract String getYohaku();
	protected void setCommon(String qrCode) {
//		Type	0	1
//		Place code	1	4
//		Holding division	5	1
//		Year	6	2
//		Round	8	2
//		Daily	10	2
//		Race	12	2
//		Ticket type	14	1
//		Ticket issue serial number	15	7
//		SC	22	6
//		CPU serial number	28	13
//		Ticket face check code	41	1
		this.kinds = qrCode.substring(0, 1);
		this.placeCd = qrCode.substring(1, 5);
		this.division = qrCode.substring(5, 6);
		this.year = qrCode.substring(6, 8);
		this.times = qrCode.substring(8, 10);
		this.daily = qrCode.substring(10, 12);
		this.raceNo = qrCode.substring(12, 14);
		this.denomination = qrCode.substring(14, 15);
		this.sequence = qrCode.substring(15, 22);
		this.sc = qrCode.substring(22, 28);
		this.cpuSequence = qrCode.substring(28, 41);
		this.checkCd = qrCode.substring(41, 42);

		this.OriginalQrCode = qrCode;
		
		this.dto = new MemorialDto();
		dto.setSyubetsu(this.kinds);
		dto.setJocode(this.placeCd);
		dto.setKaisaikbn(this.division);
		dto.setNen(this.year);
		dto.setKai(this.times);
		dto.setHi(this.daily);
		dto.setRacenum(this.raceNo);
		dto.setKensyucode(this.denomination);
		dto.setHakkennum(this.sequence);
		dto.setSc(this.sc);
		dto.setCpunum(this.cpuSequence);
		dto.setCheckcode(this.checkCd);
		dto.setKendetail(getDetail(qrCode, null) + qrCode.substring(185,190));
		IntStream.range(0, this.bets.size()).forEach(i -> {
			BetBean bet = this.bets.get(i);
			dto.setSikibetsu(bet.getShikibetsu(), i);
			dto.setUmanum(bet.getNo_1(), i);
			dto.setUmaname(bet.getName(), i);
		});
	}
	
	public List<BetBean> getBetsList() {
		return bets;
	};

	abstract public String getDetail(String detail, MemorialDto dto);
	
	public String getKinds() {
		return kinds;
	}
	public void setKinds(String kinds) {
		this.kinds = kinds;
	}
	public String getPlaceCd() {
		return placeCd;
	}
	public void setPlaceCd(String placeCd) {
		this.placeCd = placeCd;
	}
	public String getDivision() {
		return division;
	}
	public void setDivision(String division) {
		this.division = division;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getTimes() {
		return times;
	}
	public void setTimes(String times) {
		this.times = times;
	}
	public String getDaily() {
		return daily;
	}
	public void setDaily(String daily) {
		this.daily = daily;
	}
	public String getRaceNo() {
		return raceNo;
	}
	public void setRaceNo(String raceNo) {
		this.raceNo = raceNo;
	}
	public String getDenomination() {
		return denomination;
	}
	public void setDenomination(String denomination) {
		this.denomination = denomination;
	}
	public String getSequence() {
		return sequence;
	}
	public void setSequence(String sequence) {
		this.sequence = sequence;
	}
	public String getSc() {
		return sc;
	}
	public void setSc(String sc) {
		this.sc = sc;
	}
	public String getCpuSequence() {
		return cpuSequence;
	}
	public void setCpuSequence(String cpuSequence) {
		this.cpuSequence = cpuSequence;
	}
	public String getCheckCd() {
		return checkCd;
	}
	public void setCheckCd(String checkCd) {
		this.checkCd = checkCd;
	}

	public MemorialDto getDto() {
		return dto;
	}

	public void setDto(MemorialDto dto) {
		this.dto = dto;
		
		this.kinds = dto.getSyubetsu();
		this.placeCd = dto.getJocode();
		this.division = dto.getKaisaikbn();
		this.year = dto.getNen();
		this.times = dto.getKai();
		this.daily = dto.getHi();
		this.raceNo = dto.getRacenum();
		this.denomination = dto.getKensyucode();
		this.sequence = dto.getHakkennum();
		this.sc = dto.getSc();
		this.cpuSequence = dto.getCpunum();
		this.checkCd = dto.getCheckcode();

		this.OriginalQrCode = this.kinds +
							  this.placeCd +
							  this.division +
							  this.year +
							  this.times +
							  this.daily +
							  this.raceNo +
							  this.denomination +
							  this.sequence +
							  this.sc +
							  this.cpuSequence +
							  this.checkCd;
//		int len = dto.getKendetail().length();
		this.OriginalQrCode += dto.getKendetail();
//		this.OriginalQrCode += dto.getKendetail().substring(0, len-5) + getYohaku();
//		this.OriginalQrCode = this.OriginalQrCode.substring(0,185) + dto.getKendetail().substring(len-5);

		getDetail(this.OriginalQrCode, dto);
	}
	
	protected int formation(String mode, String[][] box) {
		Set<String> kumiawaseSet = new HashSet<>();

		this.getCombinationList(box, mode).forEach(e -> {
			if (!mode.equals(Baken.RENTAN) && !mode.equals(Baken.UMATAN)) {
				e.sort(Comparator.naturalOrder());
			}
			String conbinatton = e.stream().collect(Collectors.joining("-"));
			kumiawaseSet.add(conbinatton);
		});

		int zorome = 0;
		if (mode.equals(Baken.WAKUREN)) {
			zorome = Stream.of(box[2]).filter(e -> "1".equals(e)).mapToInt(e -> Integer.parseInt(e)).sum();
		}
		
		return kumiawaseSet.size() + zorome;
	}

	private List<List<String>> getCombinationList(String[][] box, String mode) {
		List<String> box1;
		List<String> box2;
		List<String> box3;
		box1 = IntStream.range(0, box[0].length).filter(i -> box[0][i].equals("1")).mapToObj(i -> String.valueOf(i+1)).collect(Collectors.toList());
		box2 = IntStream.range(0, box[1].length).filter(i -> box[1][i].equals("1")).mapToObj(i -> String.valueOf(i+1)).collect(Collectors.toList());
		if (box.length > 2 && !mode.equals(Baken.WAKUREN)) {
			box3 = IntStream.range(0, box[2].length).filter(i -> box[2][i].equals("1")).mapToObj(i -> String.valueOf(i+1)).collect(Collectors.toList());
		} else {
			box3 = new ArrayList<>();
		}

		List<List<String>> kumiawaseList = new ArrayList<>();
		box1.forEach(ea-> {
			box2.forEach(eb-> {
				if (box3.size() > 0) {
					box3.forEach(ec-> {
						Set<String> set = new HashSet<>();
						set.add(ea);
						set.add(eb);
						set.add(ec);
						if (set.size() == 3) {
							List<String> list = new ArrayList<>();
							list.add(ea);
							list.add(eb);
							list.add(ec);
							kumiawaseList.add(list);
						}
					});
				} else {
					Set<String> set = new HashSet<>();
					set.add(ea);
					set.add(eb);
					if (set.size() == 2) {
						List<String> list = new ArrayList<>();
						list.add(ea);
						list.add(eb);
						kumiawaseList.add(list);
					}
				}
			});
		});
		return kumiawaseList;
	}

	protected <T extends BakenImage> T setImageCommon(T bakenImage) {
		bakenImage.setDate("20" + this.dto.getNen(), this.dto.getKai(), this.dto.getHi());
		bakenImage.setPlace(configCache.getPlaceName(dto.getJocode()));
		bakenImage.setRace(dto.getRacenum());
		bakenImage.setKaisaiKbn(this.dto.getKaisaikbn());
		bakenImage.setQrCode(this.OriginalQrCode);
		bakenImage.setShopName(configCache.getShopName(dto.getCpunum().substring(2,4)));
		bakenImage.setRaceName(dto.getRacename());
		bakenImage.setKai(dto.getKaisu());
		bakenImage.setGrade(dto.getGrdname());
		bakenImage.setDate(dto.getKaisaiymd().substring(4));
		return bakenImage;
	}
}
