package jp.go.test.testapi.bean.baken;

import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import javax.imageio.ImageIO;

import jp.go.test.testapi.dto.MemorialDto;
import jp.go.test.testapi.image.layout.BakenImage;
import jp.go.test.testapi.image.layout.BakenImage1;

public class BakenFormat1 extends AbstractBaken implements Baken {
//	private final String yohaku = "7890123456789012345678901234567890123456789";
	// TODO Auto-generated method stub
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
		
		int total = bets.stream().mapToInt(BetBean::getQtyint).sum();
		int totalAmt = bets.stream().mapToInt(BetBean::getAmt).sum();
		this.bakenImage = super.setImageCommon(new BakenImage1());

		List<String> shikibetsuList = new ArrayList<>();
		bets.forEach(e -> {
			if (!shikibetsuList.contains(e.getShikibetsu())) {
				shikibetsuList.add(e.getShikibetsu());
			}
		});

		String shikibetsu = shikibetsuList.stream().collect(Collectors.joining(":"));
		if ("5".equals(this.kinds) && "5".equals(this.denomination)) {
			shikibetsu ="G";
		}

		this.bakenImage.setKind(shikibetsu);
		this.bakenImage.setLine(bets, shikibetsu);
		this.bakenImage.setTotal(total, totalAmt);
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
	public String getDetail(String detail, MemorialDto dto) {
		String sub = detail.substring(42,142);
		this.bets = BetBean.getList(sub, 1);
		if (dto != null) {
			IntStream.range(0, this.bets.size()).forEach(i -> {
				BetBean bet = this.bets.get(i);
				bet.setName(dto.getUmaname(i));
			}); 
		}
		return sub;
	}

}
