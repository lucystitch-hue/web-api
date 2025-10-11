package jp.go.test.testapi.image.part;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.text.NumberFormat;

public class Line1 implements Line{

	private static final int[] heightArray = {180, 165, 165, 125, 105, 90}; 
	private static final int[] boxWidthArray = {90, 90, 90, 90, 90, 90}; 
	private static final int[] boxHeightArray = {75, 75, 75, 45, 50, 45}; 
	private static final int[] noFontSizeArray = {73, 70, 70, 40, 48, 40}; 
	private static final int[] nameFontSizeArray = {73, 70, 65, 40, 48, 40}; 
	private static final int[] AmountFontSizeArray = {73, 70, 70, 70, 70, 70}; 
	private BufferedImage img;
	private Graphics2D graphics;
	private Font starFont = new Font("Noto Serif CJK",Font.PLAIN,35);
	private Font blankFont;
	private Font yenFont = new Font("Zen Old Mincho",Font.PLAIN,35);
	private Font noFont;
	private Font nameFont;
	private Font amounFont;
	private int index;

	private int boxWidth;
	private int boxHeight;
	@SuppressWarnings("unused")
	private String shikibetsu;
	private NumberFormat ft = NumberFormat.getNumberInstance();
	
	public Line1(int times, String shikibetsu) {
		this.shikibetsu = shikibetsu;
		this.index = times;
		this.img = new BufferedImage(600, heightArray[times-1], BufferedImage.TYPE_4BYTE_ABGR);
		this.graphics = this.img.createGraphics();
		this.graphics.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
		this.graphics.setColor(Color.BLACK);

		noFont = new Font("Test_font",Font.PLAIN,noFontSizeArray[times-1]);
		nameFont = new Font("IBM Plex Sans JP",Font.BOLD,nameFontSizeArray[times-1]).deriveFont(x0p7);
		blankFont = new Font("Noto Serif CJK",Font.PLAIN,nameFontSizeArray[times-1]);
		amounFont = new Font("Test_font",Font.PLAIN,AmountFontSizeArray[times-1]);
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
		this.graphics.setStroke(new BasicStroke(2));
		this.graphics.drawRect(0, 0, boxWidth, boxHeight);
		this.graphics.setFont(noFont);
		int x = Line.getX(0, boxWidth, String.valueOf(no[0]), this.graphics.getFontMetrics());
		int y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
		this.graphics.drawString(String.valueOf(no[0]), x, y);   
		
	}

	@Override
	public void setStar() {
		this.graphics.setFont(blankFont);
		int x = Line.getX(0, boxWidth, "☆", this.graphics.getFontMetrics());
		int y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
		this.graphics.drawString("☆", x, y);   

		this.graphics.setFont(starFont);
		this.graphics.drawString("☆☆☆☆☆☆☆☆☆☆☆☆", boxWidth + 10, y); 

		this.graphics.setFont(starFont);
		this.graphics.drawString("☆☆☆☆☆☆", 290, this.img.getHeight() - 20);   
		int offset = this.graphics.getFontMetrics().stringWidth("☆☆☆☆☆☆");
		this.graphics.setFont(yenFont);
		this.graphics.drawString("Yen", 290+offset, this.img.getHeight() - 10);   
		return;

	}
	
	@Override
	public void setName(String name) {
		this.graphics.setFont(nameFont);
		int y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
		this.graphics.drawString(name, boxWidth + 10, y); 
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
			int y = Line.getY(boxHeight, this.img.getHeight() - boxHeight, this.graphics.getFontMetrics());
			this.graphics.drawString(star, 290, y);   
		}
		this.graphics.setFont(index >= 5 ? amounFont.deriveFont(y0p5): amounFont);
		int len = this.graphics.getFontMetrics().stringWidth(strAmt);
		int amtStart = 500 - len;
		int y = Line.getY(boxHeight, this.img.getHeight() - boxHeight, this.graphics.getFontMetrics());
		this.graphics.drawString(strAmt, amtStart, y);   
		this.graphics.setFont(yenFont);
		this.graphics.drawString("Yen", 500, y);   

	}

}
