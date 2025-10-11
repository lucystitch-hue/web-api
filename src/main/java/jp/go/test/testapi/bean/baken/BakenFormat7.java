package jp.go.test.testapi.bean.baken;

import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.stream.Stream;

import javax.imageio.ImageIO;

import jp.go.test.testapi.dto.MemorialDto;
import jp.go.test.testapi.image.layout.BakenImage;
import jp.go.test.testapi.image.layout.BakenImage2;
import jp.go.test.testapi.image.layout.BakenImage5;
import jp.go.test.testapi.image.layout.BakenImage7;

public class BakenFormat7 extends AbstractBaken implements Baken {

	private String[] box = new String[18]; 
	private String shikibetsu;
	private int amt;

	private BakenImage bakenImage;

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
		int cnt = (int) Stream.of(box).filter(e -> Integer.parseInt(e) != 0).count();
		
		int total = 0;
		switch (shikibetsu) {
		case UMAREN:
		case WIDE:
			total = cnt * (cnt -1) / 2;
			break;
		case UMATAN:
			total = cnt * (cnt -1);
			break;
		case RENFUKU:
			total = cnt * (cnt -1) * (cnt -2) / 6;
			break;
		case RENTAN:
			total = cnt * (cnt -1) * (cnt -2);
			break;
		}
		
		int totalAmt = total * amt * 100;
		this.bakenImage = super.setImageCommon(cnt > 10 ? new BakenImage7() : new BakenImage5());

		this.bakenImage.setKind(shikibetsu);
		int[] boxes = Stream.of(box).mapToInt(e ->  Integer.parseInt(e)).toArray();
		this.bakenImage.setBox(boxes, null, null);
		this.bakenImage.setSubTotal(total, amt, 1);
		this.bakenImage.setTotal(total * amt, totalAmt);
		this.bakenImage.getImage().flush();

		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		BufferedOutputStream os = new BufferedOutputStream( bos );
		ImageIO.write( this.bakenImage.getImage(), "png", os ); // PNG format
		return bos.toByteArray();
	}

	@Override
	public void setQrCode(String qrCode) {
		super.setCommon(qrCode);
	}

	@Override
	public String getDetail(String detail ,MemorialDto dto ) {
		String data = detail.substring(42,84);
		this.shikibetsu = data.substring(0,1);
		this.box = data.substring(1,37).split("(?<=\\G.{2})");
		this.amt = Integer.parseInt(data.substring(37));
		return data;
	}

//	@Override
//	protected String getYohaku() {
//		return null;
//	}

}
