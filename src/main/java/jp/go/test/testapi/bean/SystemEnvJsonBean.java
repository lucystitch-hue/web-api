package jp.go.test.testapi.bean;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonTypeName;

import jp.go.test.testapi.dto.ASys02Dto;
import jp.go.test.testapi.dto.SysTableDto;

@JsonTypeName("systemEnv")
public class SystemEnvJsonBean {
		private List<SysTableDto> aysy01;
		private List<ASys02Dto> aysy02;
		
		public List<SysTableDto> getAysy01() {
			return aysy01;
		}
		public void setAysy01(List<SysTableDto> aysy01) {
			this.aysy01 = aysy01;
		}
		public List<ASys02Dto> getAysy02() {
			return aysy02;
		}
		public void setAysy02(List<ASys02Dto> aysy02) {
			this.aysy02 = aysy02;
		}
}
