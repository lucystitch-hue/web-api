package jp.go.test.testapi.image.part;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.text.NumberFormat;

public class Line2 implements Line{
	protected static final String UMAREN = "5";
	protected static final String UMATAN = "6";
	protected static final String WIDE = "7";
	protected static final String URAARI = "U";

	private static final int[] heightArray = {150, 150, 150, 140, 110, 72, 72, 62, 47, 47}; 
	private static final int[] boxWidthArray = {90, 90, 90, 90, 90, 90, 90, 90, 90, 90}; 
	private static final int[] boxHeightArray = {75, 75, 75, 75, 75, 65, 65, 55, 42, 42}; 
	private static final int[] noFontSizeArray = {70, 70, 70, 70, 70, 60, 60, 50, 40, 40}; 
	private static final int[] AmountFontSizeArray = {70, 70, 70, 70, 70, 70, 70, 70, 70, 70}; 
	private static final double[] SizeSchale = {1.0, 1.0, 1.0, 1.0, 1.0, .8, .8, .8, .55, .55}; 
	private BufferedImage img;
	private Graphics2D graphics;
	private Font starFont = new Font("Noto Serif CJK",Font.PLAIN,35);
	private Font yenFont = new Font("Zen Old Mincho",Font.PLAIN,35);
	private Font noFont;
	private Font delimitterFont;
	private Font amounFont;

	private int boxWidth;
	private int boxHeight;
	private String shikibetsu;
	private NumberFormat ft = NumberFormat.getNumberInstance();
	
	public Line2(int times, String shikibetsu) {
		this.shikibetsu = shikibetsu;
		this.img = new BufferedImage(600, heightArray[times-1], BufferedImage.TYPE_4BYTE_ABGR);
		this.graphics = this.img.createGraphics();
		this.graphics.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
		this.graphics.setColor(Color.BLACK);

		noFont = new Font("Test_font",Font.PLAIN,noFontSizeArray[times-1]);
		if (times > 5) {
			delimitterFont = new Font("Noto Serif CJK",Font.PLAIN,60);
		} else {
			delimitterFont = new Font("Noto Serif CJK",Font.PLAIN,70);
		}

		amounFont = new Font("Test_font",Font.PLAIN,AmountFontSizeArray[times-1]).deriveFont(AffineTransform.getScaleInstance(1d,SizeSchale[times-1]));
		boxWidth = boxWidthArray[times -1];
		boxHeight = boxHeightArray [times -1];
	}

	@Override
	public BufferedImage getImage() {
		this.graphics.dispose();
		return this.img;
	} 

	@Override
	public void setNo(int... no) {
		int no1 = no[0];
		int no2 = no[1];
		this.graphics.setStroke(new BasicStroke(2));
		this.graphics.setColor(Color.BLACK);
		if (WAKUREN.equals(shikibetsu)) {
			this.graphics.fillRect(0, 0, boxWidth, boxHeight);
			this.graphics.fillRect(boxWidth + 50 , 0, boxWidth, boxHeight);
			this.graphics.setColor(Color.WHITE);
		} else {
			this.graphics.drawRect(0, 0, boxWidth, boxHeight);
			this.graphics.drawRect(boxWidth + 50 , 0, boxWidth, boxHeight);
		}

		this.graphics.setFont(noFont);
		int x = Line.getX(0, boxWidth, String.valueOf(no1), this.graphics.getFontMetrics());
		int y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
		this.graphics.drawString(String.valueOf(no1), x, y); 

		x = Line.getX(boxWidth + 50, boxWidth, String.valueOf(no2), this.graphics.getFontMetrics());
		this.graphics.drawString(String.valueOf(no2), x, y);   
		
		this.graphics.setColor(Color.BLACK);
		if (WAKUREN.equals(shikibetsu) || UMAREN.equals(shikibetsu)) {
			this.graphics.setFont(delimitterFont);
			x = Line.getX(boxWidth, 50, String.valueOf("ｰ"), this.graphics.getFontMetrics());
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.drawString("ｰ", x, y);   
		
		} else if (WIDE.equals(shikibetsu)) {
			this.graphics.setFont(delimitterFont.deriveFont(x0p8y0p4));
			x = Line.getX(boxWidth, 50, String.valueOf("◆"), this.graphics.getFontMetrics());
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.drawString("◆", x, y);   
		
		} else if (UMATAN.equals(shikibetsu) || URAARI.equals(shikibetsu)) {
			this.graphics.setFont(delimitterFont.deriveFont(x0p4y1p8));
			x = Line.getX(boxWidth, 50, String.valueOf(UMATAN.equals(shikibetsu) ? "▶" : "◀▶"), this.graphics.getFontMetrics());
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics()) - boxHeight * 1 / 10;
			if (URAARI.equals(shikibetsu)) {
				int sp = this.graphics.getFontMetrics().stringWidth("◀") ;
				this.graphics.drawString("◀", x - 2, y);   
				this.graphics.drawString("▶", x + sp + 2, y);   
			} else {
				this.graphics.drawString("▶", x, y);   
			}
		}

	}

	@Override
	public void setStar() {
		this.graphics.setFont(delimitterFont);
		int x = Line.getX(0, boxWidth, WAKUREN.equals(shikibetsu)?"★":"☆", this.graphics.getFontMetrics());
		int y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
		this.graphics.drawString(WAKUREN.equals(shikibetsu)?"★":"☆", x, y);   

		x = Line.getX(boxWidth + 50, boxWidth, WAKUREN.equals(shikibetsu)?"★":"☆", this.graphics.getFontMetrics());
		this.graphics.drawString(WAKUREN.equals(shikibetsu)?"★":"☆", x, y);   
		
		if (WAKUREN.equals(shikibetsu) || UMAREN.equals(shikibetsu)) {
			this.graphics.setFont(delimitterFont);
			x = Line.getX(boxWidth, 50, String.valueOf("ｰ"), this.graphics.getFontMetrics());
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.drawString("ｰ", x, y);   
		
		} else if (WIDE.equals(shikibetsu)) {
			this.graphics.setFont(delimitterFont.deriveFont(x0p8y0p4));
			x = Line.getX(boxWidth, 50, String.valueOf("◆"), this.graphics.getFontMetrics());
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.drawString("◆", x, y);   
		
		} else if (UMATAN.equals(shikibetsu) || URAARI.equals(shikibetsu)) {
			this.graphics.setFont(delimitterFont.deriveFont(x0p4y1p8));
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics()) - boxHeight * 1 / 10;
			x = Line.getX(boxWidth, 50, String.valueOf(UMATAN.equals(shikibetsu) ? "▶" : "◀▶"), this.graphics.getFontMetrics());
			if (URAARI.equals(shikibetsu)) {
				int sp = this.graphics.getFontMetrics().stringWidth("◀") ;
				this.graphics.drawString("◀", x - 2, y);   
				this.graphics.drawString("▶", x + sp + 2, y);   
			} else {
				this.graphics.drawString("▶", x, y);   
			}
		}

		this.graphics.setFont(delimitterFont);
		x = Line.getX(boxWidth + 50, boxWidth, WAKUREN.equals(shikibetsu)?"★":"☆", this.graphics.getFontMetrics());
		y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
		this.graphics.drawString(WAKUREN.equals(shikibetsu)?"★":"☆", x, y);   
		
		this.graphics.setFont(starFont);
		y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
		this.graphics.drawString(WAKUREN.equals(shikibetsu)?"★★★★★★":"☆☆☆☆☆☆", 290, y);   
		this.graphics.setFont(amounFont);
		y = Line.getY(0, boxHeight,  this.graphics.getFontMetrics());
		this.graphics.setFont(yenFont);
		this.graphics.drawString("Yen", 500, y);   

		if (URAARI.equals(shikibetsu)) {
			this.graphics.drawString("Each", 245, y);   
		}

	}
	
	@Override
	public void setName(String name) {
	}

	@Override
	public void setAmt(int amt) {
		String star = "";
		String strAmt = ft.format(amt);
		if (amt < 1000) {
			star = WAKUREN.equals(shikibetsu) ? "★★★" : "☆☆☆";
		} else if (amt < 10000) {
			star = WAKUREN.equals(shikibetsu) ? "★★" : "☆☆";
		} else if (amt < 100000) {
			star = WAKUREN.equals(shikibetsu) ? "★" : "☆";
		}
		this.graphics.setColor(Color.BLACK);

		if (star.length() > 0) {
			this.graphics.setFont(starFont);
			int y = Line.getY(0, boxHeight,  this.graphics.getFontMetrics());
			this.graphics.drawString(star, 290, y);   
		}
		this.graphics.setFont(amounFont);
		int y = Line.getY(0, boxHeight,  this.graphics.getFontMetrics());
		int len = this.graphics.getFontMetrics().stringWidth(strAmt);
		int amtStart = 500 - len;
		this.graphics.drawString(strAmt, amtStart, y);   
		this.graphics.setFont(yenFont);
		this.graphics.drawString("Yen", 500, y); 
		if (URAARI.equals(shikibetsu)) {
			this.graphics.drawString("Each", 245, y);   
		}
		
	}
	
}
