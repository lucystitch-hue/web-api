package jp.go.test.testapi.bean.baken;

import jav			ImageIO.write( this.bakenImage.getImage(), "png", os ); // PNG format.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.stream.IntStream;

import javax.imageio.ImageIO;

import jp.go.test.testapi.dto.MemorialDto;
import jp.go.test.testapi.image.layout.BakenImage;
import jp.go.test.testapi.image.layout.BakenImage9;

public class BakenFormat9 extends AbstractBaken implements Baken {
	private BakenImage bakenImage;
	private String shikibetsu;
	private String nagashi;
	private int amt;
	
	private String[][] box = new String[3][18];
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
		this.bakenImage = super.setImageCommon(new BakenImage9());
		this.bakenImage.setKind(this.shikibetsu);
		
		int[] no1 = IntStream.range(0, box[0].length).filter(i -> box[0][i].equals("1")).map(i -> i+1).toArray();
		int[] no2 = IntStream.range(0, box[1].length).filter(i -> box[1][i].equals("1")).map(i -> i+1).toArray();
		int[] no3 = IntStream.range(0, box[2].length).filter(i -> box[2][i].equals("1")).map(i -> i+1).toArray();

		int cnt = super.formation(this.shikibetsu, this.box);
		int totalAmt = cnt * amt * 100;
		this.setBox(no1, no2, no3);

		this.bakenImage.setSubTotal(cnt, amt, 1);
		this.bakenImage.setTotal(cnt * amt, totalAmt);
		this.bakenImage.getImage().flush();
		
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		BufferedOutputStream os = new BufferedOutputStream( bos );
		ImageIO.write( this.bakenImage.getImage(), "png", os ); // png format
		return bos.toByteArray();
	}

	private void setBox(int[] nos1, int[] nos2, int[] nos3) {
		this.bakenImage.setBox(nos1, nos2, nos3);
	}

	@Override
	public void setQrCode(String qrCode) {
		super.setCommon(qrCode);
	}

	@Override
	public String getDetail(String detail ,MemorialDto dto ) {
		String sub = detail.substring(42,103);

		this.shikibetsu = sub.substring(0,1);
		this.nagashi = sub.substring(1,2);
		this.amt = Integer.parseInt(sub.substring(56,61));

		this.box[0] = sub.substring(2,20).split("(?<=\\G.{1})");	
		this.box[1] = sub.substring(20,38).split("(?<=\\G.{1})");	
		this.box[2] = sub.substring(38,56).split("(?<=\\G.{1})");	

		return sub;
		
	}



}
