package jp.go.test.testapi.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.go.test.testapi.dto.ASys02Dto;
import jp.go.test.testapi.dto.SysTableDto;
import jp.go.test.testapi.mapper.SysTableMapper;

@Service
public class SystemEnvService {
	@Autowired
	SysTableMapper sysTableMapper;

	Logger logger = LoggerFactory.getLogger(SystemEnvService.class);

	public List<SysTableDto> getAsys01() {
		return sysTableMapper.getASYS01(null);
	}

	public List<ASys02Dto> getAsys02() {
		return sysTableMapper.getASYS02();
	}
}
