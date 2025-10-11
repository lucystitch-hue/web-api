package jp.go.test.testapi.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.go.test.testapi.bean.OshiUmaJsonBean;
import jp.go.test.testapi.bean.OshiUmaRankingJsonBean;
import jp.go.test.testapi.dto.A10Dto;
import jp.go.test.testapi.dto.A12Dto;
import jp.go.test.testapi.dto.J01Dto;
import jp.go.test.testapi.mapper.OshiUmaMapper;
import jp.go.test.testapi.util.CheckSum;
import jp.go.test.testapi.util.ConvertUtil;

@Service
public class OshiUmaService {
	Logger logger = LoggerFactory.getLogger(OshiUmaService.class);
	LocalDateTime baseYmd;

	@Autowired
	OshiUmaMapper oshiUmaMapper;

	private static Function<String, String> trimZenkaku = e -> e.replaceAll("　", "");

	private static String getAge(String birth, String del, String delY) {
		int birthYear = Integer.parseInt(birth);
		int thisYear = LocalDate.now().getYear();
		if ("0".equals(del)) {
			int r = thisYear - birthYear;
			return String.valueOf(r);
		} else {
			int delYear = Integer.parseInt(delY);
			int r = delYear - birthYear;
			return String.valueOf(r);
		}
	};

	private static String getUrl(String blr) {
		String procedure = "sj01ude00";
		String access = "accessU";
		String param = procedure + blr + "/";
		String checkSum = CheckSum.calculate(param);
		return "http://localhost:8080/TESTDB/" + access + ".html?CNAME=" + param + checkSum;
	}

	private Function<J01Dto, OshiUmaJsonBean> convertSearch = e -> {
		OshiUmaJsonBean r = new OshiUmaJsonBean();
		r.setBna(trimZenkaku.apply(e.getJ01bna()));
		r.setBlr(e.getJ01blr());
		r.setSexcod(e.getJ01sexcod());
		r.setAge(getAge(e.getBirthyear(), e.getJ01rahmaskbn(), e.getDelyear()));
		r.setDelyear(e.getDelyear());
		r.setTyn(e.getW05tyn());
		r.setWkb(e.getW05wkb());
		r.setRahmaskbn(e.getJ01rahmaskbn());
		r.setUrl(getUrl(e.getJ01blr()));
		r.setTorokuzumi(e.getBlr() != null ? "TRUE" : "FALSE");
		return r;
	};

	private static BiFunction<String, String, String> isHoboku = (e1, e2) -> {
		return ("0".equals(e1) && "0".equals(e2)) ? "TRUE" : "FALSE";
	};

	private Function<A10Dto, OshiUmaJsonBean> convertList = e -> {
		OshiUmaJsonBean r = new OshiUmaJsonBean();
		r.setBna(trimZenkaku.apply(e.getJ01bna()));
		r.setBlr(e.getJ01blr());
		r.setSexcod(e.getJ01sexcod());
		r.setAge(getAge(e.getBirthyear(), e.getJ01rahmaskbn(), e.getDelyear()));
		r.setDelyear(e.getDelyear());
		r.setTyn(e.getW05tyn());
		r.setWkb(e.getW05wkb());
		r.setRahmaskbn(e.getJ01rahmaskbn());
		r.setShusso(e.getCount() > 0 ? "TRUE" : "FALSE");
		r.setHoboku(isHoboku.apply(e.getJ01zkyflg(), e.getJ01rahmaskbn()));
		r.setUrl(getUrl(e.getJ01blr()));
		r.setTorokuzumi("TRUE");
		return r;
	};

	private static Function<A12Dto, OshiUmaRankingJsonBean> convertRanking = e -> {
		OshiUmaRankingJsonBean r = new OshiUmaRankingJsonBean();
		r.setRnknum(Integer.valueOf(e.getRnknum()));
		r.setBna(e.getBna());
		r.setBlr(e.getBlr());
		r.setCount(Long.valueOf(e.getTotalcount()));
		return r;
	};

	private static Function<A12Dto, OshiUmaRankingJsonBean> convertRankingWeekly = e -> {
		OshiUmaRankingJsonBean r = new OshiUmaRankingJsonBean();
		r.setRnknum(e.getRank());
		r.setBna(e.getBna());
		r.setBlr(e.getBlr());
		r.setCount(e.getWeekdif());
		return r;
	};

	public List<OshiUmaJsonBean> search(String bna, String opt, String ewtkbc, String sex, String del, String userId) {
		String keyName = ConvertUtil.toKana(bna);
		String[] keyKbc = ewtkbc.split("_");
		String[] keySex = sex.split("_");
		String[] keyDel = del.split("_");
		List<J01Dto> searchList = oshiUmaMapper.select(keyName, keyKbc, keySex, keyDel, userId, opt);
		return searchList.stream().map(convertSearch).collect(Collectors.toList());
	}

	public List<OshiUmaJsonBean> getList(String userId) {
		List<A10Dto> oshiUmaList = oshiUmaMapper.selectA10(userId);
		return oshiUmaList.stream().map(convertList).collect(Collectors.toList());
	}

	public List<OshiUmaRankingJsonBean> getRankingList() {
		List<A12Dto> rankingList = oshiUmaMapper.selectA12();
		return rankingList.stream().map(convertRanking).collect(Collectors.toList());
	}

	public List<OshiUmaRankingJsonBean> getWeeklyRankingList() {
		List<A12Dto> rankingList = oshiUmaMapper.selectA12W();
		return rankingList.stream().filter(e -> e.getRank() <= 10).map(convertRankingWeekly)
				.collect(Collectors.toList());
	}

	public void regist(String userId, String blr) {
		oshiUmaMapper.insertA10(userId, blr);
	}

	public void delete(String userId, String blr) {
		oshiUmaMapper.deleteA10(userId, blr);
	}
}
