package jp.go.test.testapi.bean.baken;

import java.io.IOException;
import java.util.List;

import jp.go.test.testapi.config.ConfigCache;
import jp.go.test.testapi.dto.MemorialDto;

public interface Baken {
	static final String TANSHO = "1";
	static final String FUKUSHO = "2";
	static final String WAKUREN = "3";
	static final String UMAREN = "5";
	static final String UMATAN = "6";
	static final String WIDE = "7";
	static final String RENFUKU = "8";
	static final String RENTAN = "9";
	static final String GANBARE = "G";
	static final String URAARI = "U";
	void setConfigCache(ConfigCache configCache);
	byte[] getImage();
	byte[] genarateImage() throws IOException;
	void setQrCode(String qrCode);
	MemorialDto getDto();
	void setDto(MemorialDto dto);
	List<BetBean> getBetsList();
}
