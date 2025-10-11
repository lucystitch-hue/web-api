package jp.go.test.testapi.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.google.common.base.Predicate;

import jp.go.test.testapi.bean.OshiKishuJsonBean;
import jp.go.test.testapi.dto.A11Dto;
import jp.go.test.testapi.mapper.OshiKishuMapper;
import jp.go.test.testapi.util.CheckSum;
import jp.go.test.testapi.util.ConvertUtil;

@Service
public class OshiKishuService {
	Logger logger = LoggerFactory.getLogger(OshiKishuService.class);

	@Autowired
	OshiKishuMapper oshiKishuMapper;

	private Map<String, String> fromMap = new HashMap<String, String>() {
		{
			put("A", "AIUEO");
			put("K", "KAKIKUKEKO");
			put("S", "SASHISUSESO");
			put("T", "TACHITSUTETO");
			put("N", "N-sounds");
			put("H", "H-sounds");
			put("M", "MAMIMUMEMO");
			put("Y", "YAYUYO");
			put("R", "R-sounds");
			put("W", "WAWON");
		}
	};

	private static Function<String, String> trimZenkaku = e -> e.replaceAll("　", "");

	private static String getUrl() {
		String access = "accessK";
		return "http://localhost:8080/TESTDB/" + access + ".html";
	}

	private static String getParam(String joccode) {
		String procedure = "sw04kmk01";
		String param = procedure + joccode + "/";
		String checkSum = CheckSum.calculate(param);
		return param + checkSum;
	}

	private Function<A11Dto, OshiKishuJsonBean> convertList = e -> {
		OshiKishuJsonBean r = new OshiKishuJsonBean();
		r.setJoccode(e.getW04keyjcc());
		r.setJon(trimZenkaku.apply(e.getW04jon()));
		r.setInitial(ConvertUtil.getInitial(e.getW04phg()));
		r.setJoewkb(e.getW04joewkb());
		r.setMasflg(e.getW04masflg());
		r.setTorokuzumi(e.getJoccode() != null ? "TRUE" : "FALSE");
		r.setUrl(getUrl());
		r.setParam(getParam(e.getW04keyjcc()));
		return r;
	};

	public List<OshiKishuJsonBean> search(String initial, String userId) {
		String includeStr = fromMap.get(initial.toUpperCase());
		// System.err.println("param:" + initial + " str:" + includeStr);
		List<A11Dto> searchList = oshiKishuMapper.select(userId);
		return searchList.stream().map(convertList).filter(e -> {
			if (includeStr == null) {
				return true;
			}
			return includeStr.indexOf(e.getInitial()) >= 0;
		}).collect(Collectors.toList());
	}

	public List<OshiKishuJsonBean> getList(String userId) {
		List<A11Dto> oshiKishuList = oshiKishuMapper.selectA11(userId);
		return oshiKishuList.stream().map(convertList).collect(Collectors.toList());
	}

	public void regist(String userId, String joccode) {
		oshiKishuMapper.insertA11(userId, joccode);
	}

	public void delete(String userId, String joccode) {
		oshiKishuMapper.deleteA11(userId, joccode);
	}
}
