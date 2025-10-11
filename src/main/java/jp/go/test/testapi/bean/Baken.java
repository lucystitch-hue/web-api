package jp.go.test.testapi.bean;

import java.util.List;

import jp.go.test.testapi.dto.MemorialDto;

public interface Baken {
	byte[] getImage();
	void regist();
	void delete();
	byte[] genarateImage();
	void setQrCode(String qrCode);
	MemorialDto getDto();
	void setDto(MemorialDto dto);
	List<BetBean> getBetsList();
}
