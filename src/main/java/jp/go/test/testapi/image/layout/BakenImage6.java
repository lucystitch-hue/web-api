package jp.go.test.testapi.image.layout;

import java.awt.Color;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.util.List;

import javax.imageio.ImageIO;

import org.springframework.core.io.ClassPathResource;

import jp.go.test.testapi.bean.baken.BetBean;
import jp.go.test.testapi.image.part.Formation;

public class BakenImage6 extends BakenImage {
	private String nagashi;
	private String multi;
	protected AffineTransform x0p5y2 = AffineTransform.getScaleInstance(.5, 2d);

	@Override
	public void setKind(String val) {
		shikibetsu = val.substring(0,1);
		nagashi = val.substring(1,2);
		multi = val.substring(2,3);

		String filename = "3rentan.png";
		String nagashiFile = null;
		switch(nagashi) {
		case "1":
		case "2":
		case "3":
			nagashiFile = "j2nagashi.png";
			break;
		default:
			nagashiFile = "j1nagashi.png";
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

		if (multi.equals("1")) {
			this.graphics.fillRect(600, 570, 125, 55);
			this.graphics.setColor(Color.WHITE);
			this.graphics.setFont(multiFont.deriveFont(x0p7));
			int x = getX(600, 125, "Multi", this.graphics.getFontMetrics());
			int y = getY(570, 55, this.graphics.getFontMetrics());
			this.graphics.drawString("Multi", x, y); 
		}

		this.graphics.setFont(yenFont);
		final int leftJ1 = getX(605, 150, "(Axis)", this.graphics.getFontMetrics());
		final int leftJ2 = getX(808, 150, "(Axis)", this.graphics.getFontMetrics());
		final int leftJ3 = getX(1010, 150, "(Axis)", this.graphics.getFontMetrics());
		this.graphics.setColor(Color.BLACK);

		switch (nagashi) {
		case "1":
			this.graphics.drawString("(Axis)", leftJ1, 235); 
			this.graphics.drawString("(Axis)", leftJ2, 235); 
			break;
		case "2":
			this.graphics.drawString("(Axis)", leftJ2, 235); 
			this.graphics.drawString("(Axis)", leftJ3, 235); 
			break;
		case "3":
			this.graphics.drawString("(Axis)", leftJ1, 235); 
			this.graphics.drawString("(Axis)", leftJ3, 235); 
			break;
		case "4":
		case "7":
			this.graphics.drawString("(Axis)", leftJ1, 235); 
			break;
		case "5":
		case "8":
			this.graphics.drawString("(Axis)", leftJ2, 235); 
			break;
		case "6":
		case "9":
			this.graphics.drawString("(Axis)", leftJ3, 235); 
			break;
		}
	}

	private BufferedImage get3rentan(int[] no) {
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
			formation.setMax(16);
		}
		formation.setValues(no);
		formation.drowImage();
		return formation.getImage();
	}

	@Override
	public void setBox(int[] no1, int[] no2, int[] no3) {
		String delimtter = "ｰ";
		BufferedImage left = get3rentan(no1);
		BufferedImage center = get3rentan(no2);
		BufferedImage right = get3rentan(no3);
		this.graphics.drawImage(left, 605, 240, left.getWidth(), left.getHeight(), null);
		this.graphics.drawImage(center, 808, 240, right.getWidth(), right.getHeight(), null);
		this.graphics.drawImage(right, 1010, 240, right.getWidth(), right.getHeight(), null);
		this.graphics.setColor(Color.BLACK);
		this.graphics.setFont(starFont);
		if (multi.equals("0")) {
			delimtter = "▶";
			this.graphics.setFont(starFont.deriveFont(x0p5y2));
		}
		int x = getX(605 + left.getWidth(), 808 - (605 + left.getWidth()), delimtter, this.graphics.getFontMetrics());
		int y = getY(240, left.getHeight(), this.graphics.getFontMetrics());
		this.graphics.drawString(delimtter, x, y);   
		x = getX(808 + center.getWidth(), 1010 - (808 + left.getWidth()), delimtter, this.graphics.getFontMetrics());
		this.graphics.drawString(delimtter, x, y);   
	}

	@Override
	public void setLine(List<BetBean> bets, String shikibetsu) {
		// TODO Auto-generated method stub
		
	}
}
