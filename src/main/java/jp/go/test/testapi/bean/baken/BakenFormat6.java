package jp.go.test.testapi.bean.baken;

import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.stream.IntStream;

import javax.imageio.ImageIO;

import jp.go.test.testapi.dto.MemorialDto;
import jp.go.test.testapi.image.layout.BakenImage;
import jp.go.test.testapi.image.layout.BakenImage3;
import jp.go.test.testapi.image.layout.BakenImage6;

public class BakenFormat6 extends AbstractBaken implements Baken {
	private BakenImage bakenImage;
	private String shikibetsu;
	private String nagashi;
	private int amt;
	private String multi;
	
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
		this.bakenImage = super.setImageCommon(this.shikibetsu.equals(RENTAN) ? new BakenImage6(): new BakenImage3());
		this.bakenImage.setKind(this.shikibetsu+ this.nagashi + this.multi + super.kinds);
		

		int[] nos = new int[18];
		int[] no1 = IntStream.range(0, box[0].length).filter(i -> box[0][i].equals("1")).map(i -> i+1).toArray();
		int[] no2 = IntStream.range(0, box[1].length).filter(i -> box[1][i].equals("1")).map(i -> i+1).toArray();
		int[] no3 = IntStream.range(0, box[2].length).filter(i -> box[2][i].equals("1")).map(i -> i+1).toArray();

		if (UMATAN.equals(shikibetsu) || RENFUKU.equals(shikibetsu)) {
			int start = 1;
			int m = multi.equals("1") ? 2 : 1;
			int cnt = (int) IntStream.of(no3).count();
			if (this.nagashi.equals("7")) {
				cnt = cnt * (cnt -1) / 2;
			}
			int totalAmt = cnt * amt * 100;
			nos [0] = IntStream.of(no1).filter(e -> e > 0).findAny().orElse(0);
			if ("3".equals(nagashi)) {
				nos [1] = IntStream.of(no2).filter(e -> e > 0).findAny().orElse(0);
				start = 2;
			}

			System.arraycopy(no3, 0, nos, start, no3.length);
			this.bakenImage.setBox(nos, null, null);
			this.bakenImage.setSubTotal(cnt, amt, m);
			this.bakenImage.setTotal(cnt * amt * m , totalAmt * m);
			this.bakenImage.getImage().flush();
		} else {
			int m = this.getMulti();
			int cnt = super.formation(this.shikibetsu, this.box);
			int totalAmt = cnt * amt * 100;
			this.setBox(no1, no2, no3);
			this.bakenImage.setSubTotal(cnt, amt, m);
			this.bakenImage.setTotal(cnt * amt * m , totalAmt * m);
			this.bakenImage.getImage().flush();
			
		}
		
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		BufferedOutputStream os = new BufferedOutputStream( bos );
		ImageIO.write( this.bakenImage.getImage(), "png", os ); // PNG format
		return bos.toByteArray();
	}

	private void setBox(int[] nos1, int[] nos2, int[] nos3) {

		switch (nagashi) {
		case "1":
		case "2":
		case "3":
		case "4":
		case "5":
		case "6":
			this.bakenImage.setBox(nos1, nos2, nos3);
			break;
//		case "2":
//			this.bakenImage.setBox(nos3, nos1, nos2);
//			break;
//		case "3":
//			this.bakenImage.setBox(nos1, nos3, nos2);
//			break;
		case "7":
			this.bakenImage.setBox(nos1, nos3, nos3);
			break;
		case "8":
			this.bakenImage.setBox(nos3, nos1, nos3);
			break;
		case "9":
			this.bakenImage.setBox(nos3, nos3, nos1);
			break;
		}
	}
	@Override
	public void setQrCode(String qrCode) {
		super.setCommon(qrCode);
	}

	@Override
	public String getDetail(String detail ,MemorialDto dto ) {
		String sub = detail.substring(42,104);

		this.shikibetsu = sub.substring(0,1);
		this.nagashi = sub.substring(1,2);
		this.amt = Integer.parseInt(sub.substring(56,61));
		this.multi = sub.substring(61,62);

		this.box[0] = sub.substring(2,20).split("(?<=\\G.{1})");	
		this.box[1] = sub.substring(20,38).split("(?<=\\G.{1})");	
		this.box[2] = sub.substring(38,56).split("(?<=\\G.{1})");	

		return sub;
		
	}

	private int getMulti() {
		if ("0".equals(this.multi)) {
			return 1;
		}
		switch(this.nagashi) {
		case "1":
		case "2":
		case "3":
			return 6;
		default:
			return 3;
		}
	}


}
