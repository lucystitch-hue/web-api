package jp.go.test.testapi.image.layout;

import java.awt.image.BufferedImage;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.imageio.ImageIO;

import org.springframework.core.io.ClassPathResource;

import jp.go.test.testapi.bean.baken.BetBean;
import jp.go.test.testapi.image.part.Lines;

public class BakenImage4 extends BakenImage {

	@Override
	public void setKind(String shikibetsu) {
		if (shikibetsu.length() > 1) {
			this.setKInd(shikibetsu.split(":"));
			return;
		}
		
		String filename = null;
		
		switch (shikibetsu) {
		case TANSHO:
//			strKind = "Win";
			filename = "win.png";
			break;
		case FUKUSHO:
//			strKind = "Place";
			filename = "placeshow.png";
			break;
		case WAKUREN:
//			strKind = "Bracket Quinella";
			filename = "wakuren.png";
			break;
		case UMAREN:
//			strKind = "Quinella";
			filename = "umaren.png";
			break;
		case UMATAN:
//			strKind = "Exacta";
			filename = "umatan.png";
			break;
		case WIDE:
//			strKind = "Quinella Place";
			filename = "wide.png";
			break;
		case RENFUKU:
//			strKind = "Trio";
			filename = "3renfuku.png";
			break;
		case RENTAN:
//			strKind = "Trifecta";
			filename = "3rentan.png";
			break;
		}
		try {
			ClassPathResource resource = new ClassPathResource(IMAGEPATH + filename);
			BufferedImage img = ImageIO.read(resource.getFile());
			
			this.graphics.drawImage(img, 400, 65, 232, 562, null);
	
		} catch (Throwable e) {
		}
	}

	private void setKInd(String[] shikibetsu) {
		AtomicInteger offset = new AtomicInteger();
		offset.set(0);
		Arrays.asList(shikibetsu).forEach(el -> {
			String filename = null;
			switch (el) {
			case TANSHO:
//				strKind = "Win";
				filename = "win_h.png";
				break;
			case FUKUSHO:
//				strKind = "Place";
				filename = "placeshow_h.png";
				break;
			case WAKUREN:
//				strKind = "Bracket Exacta";
				filename = "wakuren_h.png";
				break;
			case UMAREN:
//				strKind = "Exacta";
				filename = "umaren_h.png";
				break;
			case UMATAN:
//				strKind = "Quinella";
				filename = "umatan_h.png";
				break;
			case WIDE:
//				strKind = "Wide";
				filename = "wide_h.png";
				break;
			case RENFUKU:
//				strKind = "Trio";
				filename = "3renfuku_h.png";
				break;
			case RENTAN:
//				strKind = "Trifecta";
				filename = "3rentan_h.png";
				break;
			}
			this.graphics.drawImage(getResourceImage(filename), 400, 65 + offset.getAndAdd(280) , 232, 274, null);
			
		});
		
	}
	
	@Override
	public void setLine(List<BetBean> bets, String shikibetsu) {

		if (shikibetsu.length() > 1) {
			this.setLine(bets, shikibetsu.split(":"));
			return;
		}

		Lines lines = new Lines(bets, shikibetsu, bets.size());
		AtomicInteger i = new AtomicInteger();
		if (bets.size() <= 3 ) {
			i.set(150);
		} else if (bets.size() <= 4 ) {
			i.set(80);
		} else {
			i.set(65);
		}

		lines.getLineImageList().forEach( e-> {
			this.graphics.drawImage(e, 590, i.getAndAdd(e.getHeight()+10), e.getWidth(), e.getHeight(), null);
		});
		
	}

	private  void setLine(List<BetBean> bets, String[] shikibetsu) {

		Map<String,List<BetBean>> betMap = bets.stream().collect(Collectors.groupingBy(BetBean::getShikibetsu));
		
		AtomicInteger offSet = new AtomicInteger();
		offSet.set(0);
		
		Stream.of(shikibetsu).forEach(key -> {
			List<BetBean> betList = betMap.get(key);
			int ix = betList.size();
			if (ix <= 2) {
				ix = 6;
			} else if (ix > 1) {
				ix = ix * 2;
			}
			Lines lines = new Lines(betList, key,ix);
			AtomicInteger i = new AtomicInteger();
			i.set(65);
			int offsetH = 5;
			lines.getLineImageList().forEach( e-> {
				this.graphics.drawImage(e, 590, i.getAndAdd(e.getHeight()+offsetH) + offSet.get(), e.getWidth(), e.getHeight(), null);
			});
			offSet.getAndAdd(285);
		});
	}

	@Override
	public void setBox(int[] no1, int[] no2, int[] no3) {
		// TODO Auto-generated method stub
		
	}
}
