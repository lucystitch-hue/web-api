package jp.go.test.testapi.bean.baken;

import java.io.B			ImageIO.write( this.bakenImage.getImage(), "png", os ); // PNG formatfferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.stream.Stream;

import javax.imageio.ImageIO;

import jp.go.test.testapi.dto.MemorialDto;
import jp.go.test.testapi.image.layout.BakenImage;
import jp.go.test.testapi.image.layout.BakenImage3;

public class BakenFormat3 extends AbstractBaken implements Baken {
	private BakenImage bakenImage;
	private String shikibetsu;
	private String jiku;
	private String nagashi;
	private int amt;
	private String[] box = new String[18];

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
		int totalAmt = cnt * amt * 100;
		int[] nos = this.shikibetsu.equals("3") ? new int[9] : new int[18];
		nos[0] = Integer.parseInt(this.jiku);
		int j = 1;
		
		for (int i = 0; i < box.length; i++) {
			if (box[i].equals("1")) {
				nos[j++] = i + 1 ;
			}
		}

		this.bakenImage = super.setImageCommon(new BakenImage3());
		this.bakenImage.setKind(this.shikibetsu + this.nagashi + "0" + super.kinds);
		this.bakenImage.setBox(nos, null, null);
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

		String sub = detail.substring(42,69);
		for (int i=0; i < this.box.length; i++) {
			int st = 9 + i;
			this.box[i] = sub.substring(st, st+1);
		}
		this.shikibetsu = sub.substring(0,1);
		this.nagashi = sub.substring(1,2);
		this.jiku = sub.substring(2,4);
		this.amt = Integer.parseInt(sub.substring(4,9));
		System.out.println("BOX:[" + this.box + "]");

		return sub;
	}

//	@Override
//	protected String getYohaku() {
//		return null;
//	}

}
