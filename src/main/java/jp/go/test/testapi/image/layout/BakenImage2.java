package jp.go.test.testapi.image.layout;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.util.Arrays;
import java.util.List;

import javax.imageio.ImageIO;

import org.springframework.core.io.ClassPathResource;

import jp.go.test.testapi.bean.baken.BetBean;
import jp.go.test.testapi.image.part.Line;

public class BakenImage2 extends BakenImage {
    protected int margin; 
    protected int imageHight;
    protected int lineHight;
    protected int fontSize;
    protected int StarSize;
    
	@Override
	public void setKind(String shikibetsu) {
		String filename = null;
		this.shikibetsu = shikibetsu;
		
		switch (shikibetsu) {
		case WAKUREN:
//			strKind = "Bracket Exacta";
			filename = "wakuren.png";
			break;
		case UMAREN:
//			strKind = "Exacta";
			filename = "umaren.png";
			break;
		case UMATAN:
//			strKind = "Quinella";
			filename = "umatan.png";
			break;
		case WIDE:
//			strKind = "Wide";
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
			ClassPathResource resource = new ClassPathResource(IMAGEPATH + "box.png");
			BufferedImage img = ImageIO.read(resource.getFile());
			
			this.graphics.drawImage(img, 595, 55, 575, 125, null);
		} catch (Throwable e) {
		}
	}

	@Override
	public void setBox(int[] no1, int[] no2, int[] no3) {
		this.margin = 200;
        this.imageHight = 180;
        this.lineHight = 160;
        this.fontSize = 73;
        this.StarSize = 75;
		int[] a = Arrays.copyOfRange(no1, 0, 5);
		int[] b;
		if (no1.length > 5 ) {
			b = Arrays.copyOfRange(no1, 5, this.shikibetsu.equals(WAKUREN) ? 8 : 10);
		} else {
			b = this.shikibetsu.equals(WAKUREN) ? new int[]{0,0,0} : new int[]{0,0,0,0,0};
		}
		setBox(a, 0);
		setBox(b, 200);
	}

	protected  void setBox(int[] nos, int offset ) {
		BufferedImage img = new BufferedImage(600, imageHight, BufferedImage.TYPE_4BYTE_ABGR); 
		AffineTransform x1p5y2 = AffineTransform.getScaleInstance(1.5, 2d);
		Font noFont = new Font("Test_font",Font.PLAIN,fontSize).deriveFont(x1p5y2);
		Font starFont = new Font("Noto Serif CJK",Font.PLAIN,StarSize);
		Graphics2D g = img.createGraphics();

		int start = 0;
		int h = lineHight;
		int w = 105;
		int space = 10; 
		for (int no : nos) {
			if (no == 0) {
				g.setFont(starFont);
				int x = Line.getX(start, w, "☆", this.graphics.getFontMetrics());
				int y = h * 7 / 10;
				g.setColor(Color.BLACK);
				g.drawString("3".equals(shikibetsu) ? "★": "☆", x, y);   
			} else {
				g.setStroke(new BasicStroke(2));
				g.setColor(Color.BLACK);
				if ("3".equals(shikibetsu)) {
					g.fillRect(start, 0, w, h);
					g.setColor(Color.WHITE);
				} else {
					g.drawRect(start,0,w,h);
				}
				g.setFont(noFont);
				int x = Line.getX(start, w, String.valueOf(no), g.getFontMetrics());
				int y = h * 4 / 5;
				g.drawString(String.valueOf(no), x, y);   
			}
			start += w	+ space;
		}
		this.graphics.drawImage(img, 590, margin + offset, img.getWidth(), img.getHeight(), null);
	}

	@Override
	public void setLine(List<BetBean> bets, String shikibetsu) {
		// TODO Auto-generated method stub
		
	}
}
