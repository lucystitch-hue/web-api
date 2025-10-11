package jp.go.test.testapi.image.part;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.text.NumberFormat;

public class Line3 implements Line{
	static final String TRI_RENFUKU = "8";
	static final String TRI_RENTAN = "9";

	private static final int[] heightArray = {150, 150, 150, 140, 110, 72, 72, 62, 47, 47}; 
	private static final int[] boxWidthArray = {75, 75, 75, 75, 75, 75, 75, 75, 75, 75}; 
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
	
	public Line3(int times, String shikibetsu) {
		this.shikibetsu = shikibetsu;
		this.img = new BufferedImage(600, heightArray[times-1], BufferedImage.TYPE_4BYTE_ABGR);
		this.graphics = this.img.createGraphics();
		this.graphics.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
		this.graphics.setColor(Color.BLACK);

		noFont = new Font("Test_font",Font.PLAIN,noFontSizeArray[times-1]).deriveFont(x1p2);
		delimitterFont = new Font("Noto Serif CJK",Font.PLAIN,noFontSizeArray[times-1]);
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
		int no3 = no[2];
		this.graphics.setStroke(new BasicStroke(2));
		this.graphics.setColor(Color.BLACK);

		this.graphics.drawRect(0, 0, boxWidth, boxHeight);
		this.graphics.drawRect(boxWidth + 25 , 0, boxWidth, boxHeight);
		this.graphics.drawRect(boxWidth * 2 + 50 , 0, boxWidth, boxHeight);

		this.graphics.setFont(noFont);
		int x = Line.getX(0, boxWidth, String.valueOf(no1), this.graphics.getFontMetrics());
		int y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
		this.graphics.drawString(String.valueOf(no1), x, y); 

		x = Line.getX(boxWidth + 25, boxWidth, String.valueOf(no2), this.graphics.getFontMetrics());
		this.graphics.drawString(String.valueOf(no2), x, y);   

		x = Line.getX(boxWidth * 2 + 50, boxWidth, String.valueOf(no3), this.graphics.getFontMetrics());
		this.graphics.drawString(String.valueOf(no3), x, y);   
		
		if (TRI_RENFUKU.equals(shikibetsu)) {
			this.graphics.setFont(delimitterFont.deriveFont(x0p5));
			x = Line.getX(boxWidth, 25, String.valueOf("ｰ"), this.graphics.getFontMetrics());
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.drawString("ｰ", x, y);   

			x = Line.getX(boxWidth * 2 + 25, 25, "ｰ", this.graphics.getFontMetrics());
			this.graphics.drawString("ｰ", x, y);   

		} else {
			this.graphics.setFont(delimitterFont.deriveFont(x0p4y1p5));
			x = Line.getX(boxWidth, 25, String.valueOf("▶"), this.graphics.getFontMetrics());
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics())  - boxHeight * 1 / 10;
			this.graphics.drawString("▶", x, y);   

			x = Line.getX(boxWidth * 2 + 25, 25, "▶", this.graphics.getFontMetrics());
			this.graphics.drawString("▶", x, y);   
		}

	}

	@Override
	public void setStar() {
		this.graphics.setFont(delimitterFont);
		int x = Line.getX(0, boxWidth, "☆", this.graphics.getFontMetrics());
		int y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
		this.graphics.drawString("☆", x, y);   

		x = Line.getX(boxWidth + 25, boxWidth, "☆", this.graphics.getFontMetrics());
		this.graphics.drawString("☆", x, y);   

		x = Line.getX(boxWidth *2 + 50, boxWidth, "☆", this.graphics.getFontMetrics());
		this.graphics.drawString("☆", x, y);   
		
		if (TRI_RENFUKU.equals(shikibetsu)) {
			this.graphics.setFont(delimitterFont.deriveFont(x0p5));
			x = Line.getX(boxWidth, 25, String.valueOf("ｰ"), this.graphics.getFontMetrics());
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.drawString("ｰ", x, y);   

			x = Line.getX(boxWidth * 2 + 25, 25, String.valueOf("ｰ"), this.graphics.getFontMetrics());
			this.graphics.drawString("ｰ", x, y);

		} else {
			this.graphics.setFont(delimitterFont.deriveFont(x0p4y1p5));
			x = Line.getX(boxWidth, 25, String.valueOf("▶"), this.graphics.getFontMetrics());
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics())  - boxHeight * 1 / 10;
			this.graphics.drawString("▶", x, y);   

			x = Line.getX(boxWidth * 2 + 25, 25, "▶", this.graphics.getFontMetrics());
			this.graphics.drawString("▶", x, y);   
		}
		
		this.graphics.setFont(starFont);
		y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
		this.graphics.drawString("☆☆☆☆☆☆", 290, y);   
		this.graphics.setFont(amounFont);
		y = Line.getY(0, boxHeight,  this.graphics.getFontMetrics());
		this.graphics.setFont(yenFont);
		this.graphics.drawString("Yen", 500, y);   

	}
	
	@Override
	public void setName(String name) {
	}

	@Override
	public void setAmt(int amt) {
		String star = "";
		String strAmt = ft.format(amt);
		if (amt < 1000) {
			star = "☆☆☆";
		} else if (amt < 10000) {
			star = "☆☆";
		} else if (amt < 100000) {
			star = "☆";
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
		
	}
	
}
