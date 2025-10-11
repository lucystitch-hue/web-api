package jp.go.test.testapi.bean.baken;

impo			ImageIO.write( this.bakenImage.getImage(), "png", os ); // PNG formatt java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.stream.IntStream;

import javax.imageio.ImageIO;

import jp.go.test.testapi.dto.MemorialDto;
import jp.go.test.testapi.image.layout.BakenImage;
import jp.go.test.testapi.image.layout.BakenImage8;

public class BakenFormat8 extends AbstractBaken implements Baken {
	private BakenImage bakenImage;
	private String shikibetsu;
	private String shiteiNo;
	private String chakujun;
	private int cnt;
	private int amt;

	@Override
	public byte[] getImage() {
		byte[] image = null;
		try {
			image =  this.genarateImage();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return image;
	}

	@Override
	public byte[] genarateImage() throws IOException {
		this.bakenImage = super.setImageCommon(new BakenImage8());
		this.bakenImage.setKind(this.shikibetsu + this.shiteiNo + this.chakujun);
		int totalAmt = cnt * amt * 100;
		this.bakenImage.setLine(this.bets, this.shikibetsu);
		this.bakenImage.setSubTotal(cnt, amt, 1);
		this.bakenImage.setTotal(cnt * amt, totalAmt);
		this.bakenImage.getImage().flush();
		
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		BufferedOutputStream os = new BufferedOutputStream( bos );
		ImageIO.write( this.bakenImage.getImage(), "png", os ); // png format
		return bos.toByteArray();
	}

	@Override
	public void setQrCode(String qrCode) {
		super.setCommon(qrCode);
	}

	
	@Override
	public String getDetail(String detail ,MemorialDto dto ) {
		String sub =  detail.substring(42,115);
		shikibetsu = sub.substring(0,1);
		shiteiNo = sub.substring(1,3);
		chakujun = sub.substring(3,4);
		cnt = Integer.parseInt(sub.substring(4,6));
		amt = Integer.parseInt(sub.substring(6,11));
		this.bets = BetBean.getList(sub, 8);

		if (dto != null) {
			IntStream.range(0, this.bets.size()).forEach(i -> {
				BetBean bet = this.bets.get(i);
				bet.setName(dto.getUmaname(i));
			}); 
		}
		return sub;
	}

//	@Override
//	protected String getYohaku() {
//		return null;
//	}

}
