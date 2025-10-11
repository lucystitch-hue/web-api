package jp.go.test.testapi.image.layout;

import java.awt.Color;
import java.awt.Font;
import java.awt.image.BufferedImage;
import java.text.NumberFormat;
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

public class BakenImage1 extends BakenImage {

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
//			strKind = "Bracket Exacta";
			filename = "wakuren.png";
			break;
		case UMAREN:
//			strKind = "Exacta";
			filename = "umaren.png";
			break;
		case WIDE:
//			strKind = "Wide";
			filename = "wide.png";
			break;
		case GANBARE:
//			strKind = "Good luck";
			filename = "win_placeshow.png";
			break;
		}
		try {
			ClassPathResource resource = new ClassPathResource(IMAGEPATH + filename);
			BufferedImage img = ImageIO.read(resource.getFile());
			
			this.graphics.drawImage(img, 400, 65, 232, 562, null);
	
		} catch (Throwable e) {
		}
		
		if (shikibetsu.equals("G")) {
			try {
				ClassPathResource resource = new ClassPathResource(IMAGEPATH + "ganbare.png");
				BufferedImage img = ImageIO.read(resource.getFile());
				
				this.graphics.drawImage(img, 595, 55, 575, 125, null);
			} catch (Throwable e) {
			}
			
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
			case WIDE:
//				strKind = "Wide";
				filename = "wide_h.png";
				break;
			}
//			try {
//				ClassPathResource resource = new ClassPathResource(IMAGEPATH + filename);
//				BufferedImage img = ImageIO.read(resource.getFile());
//				
//				this.graphics.drawImage(img, 400, 65 + offset.getAndAdd(280), 232, 274, null);
//		
//			} catch (Throwable e) {
//			}

			this.graphics.drawImage(getResourceImage(filename), 400, 65 + offset.getAndAdd(280) , 232, 274, null);
			
		});
		
	}
	
	@Override
	public void setLine(List<BetBean> bets, String shikibetsu) {
		if (shikibetsu.length() > 1) {
			this.setLine(bets, shikibetsu.split(":"));
			return;
		}

		Lines lines = new Lines(bets, shikibetsu,bets.size());
		AtomicInteger i = new AtomicInteger();
		if ((shikibetsu.equals(TANSHO) || shikibetsu.equals(FUKUSHO)) && bets.size() == 1) {
			i.set(265);
		} else if (shikibetsu.equals(GANBARE)) {
			i.set(265);
		} else if (shikibetsu.equals(TANSHO) || shikibetsu.equals(FUKUSHO)) {
			i.set(65);
		} else if (bets.size() <= 3 ) {
			i.set(150);
		} else if (bets.size() <= 4 ) {
			i.set(80);
		} else {
			i.set(65);
		}

		lines.getLineImageList().forEach( e-> {
			this.graphics.drawImage(e, 590, i.getAndAdd(e.getHeight()+10), e.getWidth(), e.getHeight(), null);
		});
		
		if (shikibetsu.equals("G")) {
			this.graphics.setFont(yenFont);
			this.graphics.drawString("Each", 840, 265+180-5); 
			ganbareTtl(lines);
		}
	}
	
	private  void setLine(List<BetBean> bets, String[] shikibetsu) {

		Map<String,List<BetBean>> betMap = bets.stream().collect(Collectors.groupingBy(BetBean::getShikibetsu));
		
		AtomicInteger offSet = new AtomicInteger();
		offSet.set(0);
		Stream.of(shikibetsu).forEach(key -> {
			List<BetBean> betList = betMap.get(key);
			int ix = betList.size();
			if ((key.equals(TANSHO) || key.equals(FUKUSHO)) && betList.size() > 1) {
				ix = 6;
			} else if (ix <= 2) {
				ix = 6;
			} else if (ix > 1) {
				ix = ix * 2;
			}
			Lines lines = new Lines(betList, key, ix);
			AtomicInteger i = new AtomicInteger();
			if ((key.equals(TANSHO) || key.equals(FUKUSHO)) && betList.size() == 1) {
				i.set(125);
			} else {
				i.set(65);
			}
			int offsetH = 5;
			lines.getLineImageList().forEach( e-> {
				this.graphics.drawImage(e, 590, i.getAndAdd(e.getHeight()+offsetH) + offSet.get(), e.getWidth(), e.getHeight(), null);
			});
			offSet.getAndAdd(285);
		});
	}
	
	private void ganbareTtl(Lines lines) {
		NumberFormat ft = NumberFormat.getNumberInstance();
		
		String amt = ft.format(lines.getTansho());
		String amtStar = "";
		if (amt.length() < 4) {
			amtStar = "☆☆☆☆☆☆".substring(0,6-amt.length());
		} else if (amt.length() < 7) {
			amtStar = "☆☆☆☆☆☆".substring(0,7-amt.length());
		}

		this.graphics.setFont(yenFont.deriveFont(Font.BOLD));
		this.graphics.drawString("Win", 805, 580); 
		this.graphics.setFont(stdFont);
		this.graphics.setColor(Color.BLACK);
		this.graphics.drawString(amtStar, 880, 580); 
		this.graphics.setFont(totalFont.deriveFont(y0p5));

		int len = this.graphics.getFontMetrics().stringWidth(amt);
		int amtStart = 1090 - len;
		
		this.graphics.drawString(amt, amtStart, 580); 
		this.graphics.setFont(yenFont);
		this.graphics.drawString("Yen", 1090, 580); 
			
		amt = ft.format(lines.getFukusho());
		amtStar = "";
		if (amt.length() < 4) {
			amtStar = "☆☆☆☆☆☆".substring(0,6-amt.length());
		} else if (amt.length() < 7) {
			amtStar = "☆☆☆☆☆☆".substring(0,7-amt.length());
		}

		this.graphics.setFont(yenFont.deriveFont(Font.BOLD));
		this.graphics.drawString("Place", 805, 620); 
		this.graphics.setFont(stdFont);
		this.graphics.setColor(Color.BLACK);
		this.graphics.drawString(amtStar, 880, 620); 
		this.graphics.setFont(totalFont.deriveFont(y0p5));
		this.graphics.drawString(amt, amtStart, 620); 
		this.graphics.setFont(yenFont);
		this.graphics.drawString("Yen", 1090, 620); 
			
	}

	@Override
	public void setBox(int[] no1, int[] no2, int[] no3) {
		// TODO Auto-generated method stub
		
	}
}
