package jp.go.test.testapi.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.go.test.testapi.constans.Constans;
import jp.go.test.testapi.dao.A12Repository;
import jp.go.test.testapi.exception.MessageData;

@Service
public class A12Service {

	@Autowired
	A12Repository a12Repository;
	
	public MessageData getRegistDate() {
		try {
			Map<String, Object> dataMap = new HashMap<>();
			String registDate = a12Repository.getRegistDate();
			
			dataMap.put("regisDate", registDate);
			return new MessageData(Constans.TRUE, null, dataMap);
		} catch (Exception e) {
			return new MessageData(Constans.FALSE, e.getMessage(), null);
		}
	}
}
