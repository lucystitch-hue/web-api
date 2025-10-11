package jp.go.test.testapi.image.layout;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.util.List;

import javax.imageio.ImageIO;

import org.springframework.core.io.ClassPathResource;

import jp.go.test.testapi.bean.baken.BetBean;
import jp.go.test.testapi.image.part.Line;

public class BakenImage3 extends BakenImage {
	private Font blankFont = new Font("Noto Serif CJK",Font.PLAIN,70);
	private Font starFont = new Font("Noto Serif CJK",Font.PLAIN,50);
	private Font yenFont = new Font("Zen Old Mincho",Font.PLAIN,35);
	private Font noFont = new Font("Test_font",Font.PLAIN,70);
	private AffineTransform y0p5 = AffineTransform.getScaleInstance(1d, .5);
	protected AffineTransform x0p5y2 = AffineTransform.getScaleInstance(0.5, 2d);
	private String shubetsu;
	private String nagashi;
	private String multi;
	private 	int start;

//	private String shubetsu;

	@Override
	public void setKind(String val) {
		shikibetsu = val.substring(0,1);
		nagashi = val.substring(1,2);
		multi = val.substring(2,3);
		shubetsu = val.substring(3);
		start = 1;
		String filename = null;
		String nagashiFile = null;
		switch (shikibetsu) {
		case WAKUREN:
//			strKind = "Bracket Exacta";
			filename = "wakuren.png";
			nagashiFile = "nagashi.png";
			break;
		case UMAREN:
//			strKind = "Exacta";
			filename = "umaren.png";
			nagashiFile = "nagashi.png";
			break;
		case UMATAN:
//			strKind = "Quinella";
			filename = "umatan.png";
			nagashiFile = "nagashi.png";
			if (!multi.equals("1")) {
				if (shubetsu.equals("3") || shubetsu.equals("5")) {
					if (nagashi.equals("1")) {
						nagashiFile = "nagashi1.png";
					} else {
						nagashiFile = "nagashi2.png";
					}
				}
			}
			break;
		case WIDE:
//			strKind = "Wide";
			filename = "wide.png";
			nagashiFile = "nagashi.png";
			break;
		case RENFUKU:
//			strKind = "Trio";
			filename = "3renfuku.png";
			if (nagashi.equals("3")) {
				nagashiFile = "j2nagashi.png";
				this.start = 2;
			} else {
				nagashiFile = "j1nagashi.png";
			}
			break;
		}

		try {
			ClassPathResource resource = new ClassPathResource(IMAGEPATH + filename);
			BufferedImage img = ImageIO.read(resource.getFile());
			
			this.graphics.drawImage(img, 400, 65, 232, 562, null);
	
		} catch (Throwable e) {
		}
		
		try {
			ClassPathResource resource = new ClassPathResource(IMAGEPATH + nagashiFile);
			BufferedImage img = ImageIO.read(resource.getFile());
			
			this.graphics.drawImage(img, 595, 55, 575, 125, null);
		} catch (Throwable e) {
		}
		
		this.graphics.setFont(yenFont);
		final int leftJ = getX(UMATAN.equals(shikibetsu) && "2".equals(nagashi) ? 1050 : 605, 100, "(Axis)",  this.graphics.getFontMetrics());
		final int leftA = getX(UMATAN.equals(shikibetsu) && "2".equals(nagashi) ? 605 : 760, 390, "(Opponent)", this.graphics.getFontMetrics());

		this.graphics.drawString("(Axis)", leftJ, 200); 
		this.graphics.drawString("(Opponent)", leftA, 200); 

		if (multi.equals("1")) {
			this.graphics.fillRect(600, 570, 125, 55);
			this.graphics.setColor(Color.WHITE);
			this.graphics.setFont(multiFont.deriveFont(x0p7));
			int x = getX(600, 125, "Multi", this.graphics.getFontMetrics());
			int y = getY(570, 55, this.graphics.getFontMetrics());
			this.graphics.drawString("Multi", x, y); 
		}
	}
	
	@Override
	public void setLine(List<BetBean> bets, String shikibetsu) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void setBox(int[] no1, int[] no2, int[] no3) {
		int x1;
		int y1;
		switch (shikibetsu) {
			case WAKUREN:
				this.graphics.setColor(Color.BLACK);
				this.graphics.fillRect(605 , 210, 105, 80);
				this.graphics.setColor(Color.WHITE);
				this.graphics.setFont(noFont);
				x1 = Line.getX(605, 105, String.valueOf(no1[0]), this.graphics.getFontMetrics());
				y1 = 210 + 80 * 4 / 5;
				this.graphics.drawString(String.valueOf(no1[0]), x1, y1);   
				this.graphics.setColor(Color.BLACK);
				this.graphics.setStroke(new BasicStroke(5));
				this.graphics.drawLine(710, 250, 735, 250);
				this.graphics.drawLine(735, 235, 735, 435);
				this.graphics.drawLine(735, 235, 758, 235);
				this.graphics.drawLine(735, 340, 758, 340);
				this.graphics.drawLine(735, 435, 758, 435);

				this.graphics.setStroke(new BasicStroke(2));
				break;
			case UMAREN:
			case WIDE:
			case RENFUKU:
				this.graphics.setColor(Color.BLACK);
				this.graphics.drawRect(605 , 210, 100, 80);
				this.graphics.setFont(noFont);
				x1 = Line.getX(605, 100, String.valueOf(no1[0]), this.graphics.getFontMetrics());
				y1 = 210 + 80 * 4 / 5;
				this.graphics.drawString(String.valueOf(no1[0]), x1, y1);   
				if (this.nagashi.equals("3")) {
					this.graphics.drawRect(605 , 290, 100, 80);
					this.graphics.setFont(noFont);
					x1 = Line.getX(605, 100, String.valueOf(no1[1]), this.graphics.getFontMetrics());
					y1 = 290 + 80 * 4 / 5;
					this.graphics.drawString(String.valueOf(no1[1]), x1, y1);   
				}
				this.graphics.setStroke(new BasicStroke(5));
				this.graphics.drawLine(707, 250, 732, 250);
				this.graphics.drawLine(732, 235, 732, 445);
				this.graphics.drawLine(732, 235, 758, 235);
				this.graphics.drawLine(732, 305, 758, 305);
				this.graphics.drawLine(732, 375, 758, 375);
				this.graphics.drawLine(732, 445, 758, 445);
				this.graphics.setStroke(new BasicStroke(2));
				break;
			case UMATAN:
				if ("2".equals(this.nagashi)) {
					this.graphics.setColor(Color.BLACK);
					this.graphics.drawRect(1050 , 210, 100, 80);
					this.graphics.setFont(noFont);
					x1 = Line.getX(1050, 100, String.valueOf(no1[0]), this.graphics.getFontMetrics());
					y1 = 210 + 80 * 4 / 5;
					this.graphics.drawString(String.valueOf(no1[0]), x1, y1);   
					if (this.multi.equals("1")) {
						this.graphics.setFont(blankFont);
						int x = Line.getX(995, 55, String.valueOf("ｰ"), this.graphics.getFontMetrics());
						this.graphics.drawString("ｰ", x, y1);   
					} else {
						this.graphics.setFont(blankFont.deriveFont(x0p5y2));
						int x = Line.getX(995, 55, String.valueOf("▶"), this.graphics.getFontMetrics());
						this.graphics.drawString("▶", x, 210 + 80 + 10);   
					}
				} else {
					this.graphics.setColor(Color.BLACK);
					this.graphics.drawRect(605 , 210, 100, 80);
					this.graphics.setFont(noFont);
					x1 = Line.getX(605, 100, String.valueOf(no1[0]), this.graphics.getFontMetrics());
					y1 = 210 + 80 * 4 / 5;
					this.graphics.drawString(String.valueOf(no1[0]), x1, y1);   
					if (this.multi.equals("1")) {
						this.graphics.setFont(blankFont);
						int x = Line.getX(705, 55, String.valueOf("ｰ"), this.graphics.getFontMetrics());
						this.graphics.drawString("ｰ", x, y1);   
					} else {
						this.graphics.setFont(blankFont.deriveFont(x0p5y2));
						int x = Line.getX(705, 55, String.valueOf("▶"), this.graphics.getFontMetrics());
						this.graphics.drawString("▶", x, 210 + 80 + 10);   
					}
				}
				break;
		}
		int offsetH = 0;
		int offsetW = 0;
		int x = 0;
		final int left = UMATAN.equals(shikibetsu) && "2".equals(nagashi) ? 605 : 760;

		for (int i = start; i < no1.length; i++) {
			if (WAKUREN.equals(shikibetsu)) {
				if (no1[i] != 0) {
					this.graphics.setColor(Color.BLACK);
					this.graphics.fillRect(left + offsetW, 210 + offsetH , 105, 80);
					this.graphics.setColor(Color.WHITE);
					this.graphics.setFont(noFont);
					x1 = Line.getX(left + offsetW, 105, String.valueOf(no1[i]), this.graphics.getFontMetrics());
					y1 = 210 + offsetH + 80 * 4 / 5;
					this.graphics.drawString(String.valueOf(no1[i]), x1, y1);   
				} else {
					this.graphics.setColor(Color.BLACK);
					this.graphics.setFont(starFont);
					x1 = Line.getX(left + offsetW, 105, "★", this.graphics.getFontMetrics());
					y1 = 210 + offsetH + 80 * 4 / 5;
					this.graphics.drawString("★", x1, y1);   
				}
				x++;
				offsetW += 135;
				if (x == 3) {
					x = 0;
					offsetW = 0;
					offsetH += 90;
				}
			} else {
				if (no1[i] != 0) {
					this.graphics.setColor(Color.BLACK);
					this.graphics.drawRect(left + offsetW, 210 + offsetH , 70, 50);
					this.graphics.setFont(noFont.deriveFont(y0p5));
					x1 = Line.getX(left + offsetW, 70, String.valueOf(no1[i]), this.graphics.getFontMetrics());
					y1 = 210 + offsetH + 50 * 4 / 5;
					this.graphics.drawString(String.valueOf(no1[i]), x1, y1);   
				} else {
					this.graphics.setColor(Color.BLACK);
					this.graphics.setFont(starFont);
					x1 = Line.getX(left + offsetW, 70, "☆", this.graphics.getFontMetrics());
					y1 = 210 + offsetH + 50 * 4 / 5;
					this.graphics.drawString("☆", x1, y1);   
				}
				x++;
				offsetW += 80;
				if (x == 5) {
					x = 0;
					offsetW = 0;
					offsetH += 70;
				}
			}
		}
	}
}
