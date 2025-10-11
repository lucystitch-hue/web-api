package jp.go.test.testapi.config;

import java.util.Map;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.go.test.testapi.dto.A03Dto;
import jp.go.test.testapi.mapper.SysTableMapper;
import jp.go.test.testapi.service.MemorialService;

@Service
public class ConfigCache {
	Logger logger = LoggerFactory.getLogger(MemorialService.class);

	@Autowired
	SysTableMapper sysTableMapper;
	
	private Map<String,String> shopMap;
	
	public void setValue() {
		shopMap = sysTableMapper.getA03().stream().collect(Collectors.toMap(A03Dto::getTmwcode, A03Dto::getJyonam));
//		placeMap = sysTableMapper.getC05().stream()
//				.filter(e ->e.getC05jyocod() != null && e.getC05jyonm2() != null)
//				.collect(Collectors.toMap(C05Dto::getC05jyocod, C05Dto::getC05jyonm2));
	}

	public String getShopName(String code) {
		if (code == null) {
			return null;
		}
		
		if (shopMap == null) {
			setValue();
		}

		return shopMap.get(code);
	}
	
	public String getPlaceName(String code) {
		if (code == null) {
			return null;
		}

		if (shopMap == null) {
			setValue();
		}

		String returnval =  shopMap.get(code.substring(0,2));
		return returnval != null ? returnval.toUpperCase().replaceAll("TEST", "") : "";

	}
}
