package jp.go.test.testapi.image.layout;

import java.awt.Color;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.text.NumberFormat;
import java.util.List;

import javax.imageio.ImageIO;

import org.springframework.core.io.ClassPathResource;

import jp.go.test.testapi.bean.baken.BetBean;
import jp.go.test.testapi.image.part.Formation;
import jp.go.test.testapi.image.part.FormationW;

public class BakenImage9 extends BakenImage {
	private String nagashi;
	private String multi;

	protected AffineTransform x0p5y2 = AffineTransform.getScaleInstance(.5, 2d);
	protected AffineTransform x0p8y0p4 = AffineTransform.getScaleInstance(.8, .4);

	@Override
	public void setKind(String val) {
		shikibetsu = val;
		String filename = null;
		String nagashiFile = "fomation.png";
		switch (shikibetsu) {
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
			ClassPathResource resource = new ClassPathResource(IMAGEPATH + nagashiFile);
			BufferedImage img = ImageIO.read(resource.getFile());
			
			this.graphics.drawImage(img, 595, 55, 575, 125, null);
		} catch (Throwable e) {
		}
		
		this.graphics.setFont(yenFont);

	}

	
	public void setAmount(int qty, int multi, int amt) {
		NumberFormat ft = NumberFormat.getNumberInstance();
		int offset = 0;
		this.graphics.setColor(Color.BLACK);
		this.graphics.setFont(dateFont);
		this.graphics.drawString("Number of combinations", 750, 540); 
		offset += graphics.getFontMetrics().stringWidth("Number of combinations");
		offset += 5;
		this.graphics.setFont(dateNumFont);
		this.graphics.drawString(ft.format(qty), 750+offset, 540); 
		offset += graphics.getFontMetrics().stringWidth(ft.format(qty));
		if (multi > 1) {
			this.graphics.setFont(dateFont);
			this.graphics.drawString("×", 750+offset, 540); 
			offset += graphics.getFontMetrics().stringWidth("×");
			this.graphics.setFont(dateNumFont);
			this.graphics.drawString(ft.format(multi), 750+offset, 540); 
		}

		offset = 0;
		this.graphics.setColor(Color.BLACK);
		this.graphics.setFont(dateFont);
		this.graphics.drawString("Each set", 750, 590); 
		offset += graphics.getFontMetrics().stringWidth("Each set");
		offset += 5;
		String amtStar = "";
		if (ft.format(amt).length() < 4) {
			amtStar = "☆☆☆☆☆☆".substring(0,6-ft.format(amt).length());
		} else if (ft.format(amt).length() < 7) {
			amtStar = "☆☆☆☆☆☆".substring(0,7-ft.format(amt).length());
		}
		if (amtStar.length() > 0) {
			this.graphics.setFont(dateFont.deriveFont(x0p8));
			this.graphics.drawString(amtStar, 750+offset, 590); 
			offset += graphics.getFontMetrics().stringWidth(amtStar);
		}
		this.graphics.setFont(dateNumFont);
		this.graphics.drawString(ft.format(amt), 750+offset, 590); 
		offset += graphics.getFontMetrics().stringWidth(ft.format(amt));
		this.graphics.setFont(dateFont);
		this.graphics.drawString("Yen", 750+offset, 590); 

		this.graphics.setColor(Color.BLACK);
		this.graphics.setFont(dateFont);
		this.graphics.drawString("Double:", 610, 450); 
		this.graphics.drawString("Including", 610, 490); 
		this.graphics.drawString("Frame number", 610, 530); 
	
	}
	
	private BufferedImage getWakuren(int[] no) {
		Formation formation = new FormationW(200, 250);
		int x;
		int y;
		if (no.length == 1) {
			x = 1;
			y = 1;
			formation.setYohaku(10, 10, 50, 55);
			formation.setup(x, y);
		} else if (no.length <= 4) {
			x = 2;
			y = 2;
			formation.setYohaku(10, 10, 10, 30);
			formation.setup(x, y);
		} else if (no.length <= 6) {
			x = 2;
			y = 3;
			formation.setYohaku(10, 10, 10, 20);
			formation.setup(x, y);
		} else {
			x = 2;
			y = 4;
			formation.setYohaku(10, 10, 10, 10);
			formation.setup(x, y);
		}
		formation.setValues(no);
		formation.drowImage();
		return formation.getImage();
	}

	private BufferedImage getUmaren(int[] no) {
		Formation formation = new Formation(200, 250);
		int x;
		int y;
		if (no.length == 1) {
			x = 1;
			y = 1;
			formation.setYohaku(10, 10, 50, 55);
			formation.setup(x, y);
		} else if (no.length <= 4) {
			x = 2;
			y = 2;
			formation.setYohaku(10, 10, 10, 30);
			formation.setup(x, y);
		} else if (no.length <= 6) {
			x = 3;
			y = 2;
			formation.setYohaku(10, 10, 10, 30);
			formation.setup(x, y);
		} else if (no.length <= 12) {
			x = 3;
			y = 4;
			formation.setYohaku(10, 10, 10, 20);
			formation.setup(x, y);
		} else {
			x = 4;
			y = 5;
			formation.setYohaku(10, 10, 10, 10);
			formation.setup(x, y);
		}
		formation.setValues(no);
		formation.drowImage();
		return formation.getImage();
	}

	private BufferedImage get3ren(int[] no) {
		Formation formation = new Formation(150, 250);
		int x;
		int y;
		if (no.length == 1) {
			x = 1;
			y = 1;
			formation.setYohaku(10, 10, 25, 55);
			formation.setup(x, y);
		} else if (no.length <= 4) {
			x = 2;
			y = 2;
			formation.setYohaku(10, 10, 10, 20);
			formation.setup(x, y);
		} else if (no.length <= 6) {
			x = 2;
			y = 3;
			formation.setYohaku(10, 10, 10, 10);
			formation.setup(x, y);
		} else if (no.length <= 10) {
			x = 2;
			y = 5;
			formation.setYohaku(10, 10, 10, 10);
			formation.setup(x, y);
		} else {
			x = 3;
			y = 6;
			formation.setYohaku(10, 10, 10, 10);
			formation.setup(x, y);
		}
		formation.setValues(no);
		formation.drowImage();
		return formation.getImage();
	}

	@Override
	public void setBox(int[] no1, int[] no2, int[] no3) {
		BufferedImage left;
		BufferedImage right;
		int x;
		int y;
		String delimtter = "ｰ";
		switch (shikibetsu) {
		case WAKUREN: 
			left = getWakuren(no1);
			right = getWakuren(no2);

			this.graphics.drawImage(left, 610, 200, left.getWidth(), left.getHeight(), null);
			this.graphics.drawImage(right, 900, 200, right.getWidth(), right.getHeight(), null);
			
			this.graphics.setColor(Color.BLACK);
			this.graphics.setFont(starFont);
			x = getX(610 + left.getWidth(), 900 - (610 + left.getWidth()), "ｰ", this.graphics.getFontMetrics());
			y = getY(200, left.getHeight(), this.graphics.getFontMetrics());
			this.graphics.drawString("ｰ", x, y);   

			this.graphics.setColor(Color.BLACK);
			this.graphics.setFont(yenFont);
			this.graphics.drawString("Double:", 610, 500); 
			this.graphics.drawString("Including", 610, 540); 
			this.graphics.drawString("Frame number", 610, 580); 

			if (no3.length > 0) {
				Formation formation = new FormationW(50 * no3.length, 45);
				formation.setYohaku(5, 0, 0, 0);
				formation.setup(no3.length, 1);
				formation.setValues(no3);
				formation.drowImage();
				BufferedImage zorome = formation.getImage();
				this.graphics.drawImage(zorome, 750, 470,  zorome.getWidth(), zorome.getHeight(), null);
			}
			break;
		case UMAREN: 
		case UMATAN: 
		case WIDE:
			left = getUmaren(no1);
			right = getUmaren(no2);
			this.graphics.drawImage(left, 610, 200, left.getWidth(), left.getHeight(), null);
			this.graphics.drawImage(right, 900, 200, right.getWidth(), right.getHeight(), null);
			this.graphics.setColor(Color.BLACK);
			this.graphics.setFont(starFont);
			switch(shikibetsu) {
			case UMATAN: 
				delimtter = "▶";
				this.graphics.setFont(starFont.deriveFont(x0p5y2));
				break;
			case WIDE:
				delimtter = "◆";
				this.graphics.setFont(starFont.deriveFont(x0p8y0p4));
				break;
			}
			x = getX(610 + left.getWidth(), 900 - (610 + left.getWidth()), delimtter, this.graphics.getFontMetrics());
			y = getY(200, left.getHeight(), this.graphics.getFontMetrics());
			this.graphics.drawString(delimtter, x, y);   
			break;
		case RENFUKU:
		case RENTAN:
			left = get3ren(no1);
			BufferedImage center = get3ren(no2);
			right = get3ren(no3);
			this.graphics.drawImage(left, 610, 200, left.getWidth(), left.getHeight(), null);
			this.graphics.drawImage(center, 775, 200, right.getWidth(), right.getHeight(), null);
			this.graphics.drawImage(right, 950, 200, right.getWidth(), right.getHeight(), null);
			this.graphics.setColor(Color.BLACK);
			this.graphics.setFont(starFont);
			if (shikibetsu.equals(RENTAN)) {
				delimtter = "▶";
				this.graphics.setFont(starFont.deriveFont(x0p5y2));
			}
			x = getX(610 + left.getWidth(), 775 - (610 + left.getWidth()), delimtter, this.graphics.getFontMetrics());
			y = getY(200, left.getHeight(), this.graphics.getFontMetrics());
			this.graphics.drawString(delimtter, x, y);   
			x = getX(775 + center.getWidth(), 950 - (775 + left.getWidth()), delimtter, this.graphics.getFontMetrics());
			this.graphics.drawString(delimtter, x, y);   
			break;
		}
	}


	@Override
	public void setLine(List<BetBean> bets, String shikibetsu) {
		// TODO Auto-generated method stub
		
	}
}
