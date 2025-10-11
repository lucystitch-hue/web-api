package jp.go.test.testapi.image.layout;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.image.BufferedImage;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import javax.imageio.ImageIO;

import org.springframework.core.io.ClassPathResource;

import jp.go.test.testapi.bean.baken.BetBean;
import jp.go.test.testapi.image.part.Line;
import jp.go.test.testapi.image.part.LineGL;
import jp.go.test.testapi.image.part.LineGL10;

public class BakenImage8 extends BakenImage {

	private String shiteiNo;
	private String chakujun;

	@Override
	public void setKind(String valus) {
		shikibetsu = valus.substring(0,1);
		shiteiNo = valus.substring(1,3);
		chakujun = valus.substring(3);
		
		String filename = null;
		String bannerFile = "goodluck.png";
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
		
		try {
			ClassPathResource resource = new ClassPathResource(IMAGEPATH + bannerFile);
			BufferedImage img = ImageIO.read(resource.getFile());
			
			this.graphics.drawImage(img, 595, 55, 575, 125, null);
		} catch (Throwable e) {
		}

	}
	
	@Override
	public void setLine(List<BetBean> bets, String dummy) {
		int cnt = bets.size();
		List<Line> lineList= bets.stream().map(e -> {
			Line line = cnt <= 5 ? new LineGL(shikibetsu) :new LineGL10(shikibetsu);
			line.setName(e.getName());
			line.setNo(Integer.parseInt(e.getNo_1()),Integer.parseInt(e.getNo_2()),Integer.parseInt(e.getNo_3()));
			return line;
		}).collect(Collectors.toList());

		if (lineList.size() < 5 ) {
			while (lineList.size() < 5 ) {
				Line line = new LineGL(shikibetsu);
				line.setStar();
				lineList.add(line);
			}
		} else if (lineList.size() > 5 ){
			while (lineList.size() < 10 ) {
				Line line = new LineGL10(shikibetsu);
				line.setStar();
				lineList.add(line);
			}
		}
		
		int offset = getOffset(cnt);
		AtomicInteger i = new AtomicInteger(190);
		IntStream.range(0, lineList.size()).forEach(j -> {
			BufferedImage img = lineList.get(j).getImage();
			if (j < 5) {
				this.graphics.drawImage(img, 580 + offset, j * (img.getHeight()+ 5) + 190, img.getWidth(), img.getHeight(), null);
			} else {
				this.graphics.drawImage(img, 580 + offset + 235 , (j - 5) * (img.getHeight()+ 5) + 190, img.getWidth(), img.getHeight(), null);
			}
		});

		switch (shikibetsu) {
			case TANSHO:
			case FUKUSHO:
				return;
		}

		if (isValid()) {
			String str1 = "Specified";
			String str2 = shikibetsu.equals(WAKUREN) ? "Frame number" : "Horse number";
			this.graphics.setFont(yenFont);
			this.graphics.setColor(Color.BLACK);
			int x = getX(595, 90, str1, this.graphics.getFontMetrics());
			this.graphics.drawString(str1, x, 220);
			this.graphics.drawString(str2, x, 255);
			
			this.graphics.setColor(Color.BLACK);
			this.graphics.setStroke(new BasicStroke(2));
			int no = Integer.valueOf(shiteiNo);
			if (shikibetsu.equals(WAKUREN)) {
				this.graphics.fillRect(595, 265, 90, 150);
				this.graphics.setColor(Color.WHITE);
			} else {
				this.graphics.drawRect(595, 265, 90, 150);
			}
			this.graphics.setFont(noFont.deriveFont(y2));
			int x1 = getX(595, 90, String.valueOf(no), this.graphics.getFontMetrics());
			int y1 = getY(265, 150, this.graphics.getFontMetrics());
			this.graphics.drawString(String.valueOf(no), x1, y1);

			this.graphics.setColor(Color.BLACK);
			if (shikibetsu.equals(RENTAN) || shikibetsu.equals(UMATAN)) {
				this.graphics.setFont(yenFont);
				switch (chakujun) {
				case " ":
				case "0":
					this.graphics.drawString("Order of arrival", x, 450);
					this.graphics.drawString("Specified", x, 485);
					this.graphics.drawString("None", x, 520);
					break;
				case "1":
					this.graphics.drawString("1st", x, 450);
					this.graphics.drawString("Specified", x, 485);
					break;
				case "2":
					this.graphics.drawString("2nd", x, 450);
					this.graphics.drawString("Specified", x, 485);
					break;
				case "3":
					this.graphics.drawString("3rd", x, 450);
					this.graphics.drawString("Specified", x, 485);
					break;
				}
			}
		}
	}
	
	private boolean isValid() {
		if ("  ".equals(shiteiNo)) {
			return false;
		}
		if ("00".equals(shiteiNo)) {
			return false;
		}
		return true;
	}
	
	private int getOffset(int cnt) {
		switch (shikibetsu) {
		case TANSHO:
		case FUKUSHO:
			return 28;
		default:
			if (cnt > 5) {
				return 120;
			}
			return 170;
		}
	}

	@Override
	public void setBox(int[] no1, int[] no2, int[] no3) {
		// TODO Auto-generated method stub
		
	}
}
