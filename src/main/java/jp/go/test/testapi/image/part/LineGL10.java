package jp.go.test.testapi.image.part;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;

public class LineGL10 extends LineGL{

	private BufferedImage img;
	private Graphics2D graphics;

	private static final int ST2_1 = 0;
	private static final int ST2_2 = 120;
	private static final int ST3_1 = 0;
	private static final int ST3_2 = 80;
	private static final int ST3_3 = 160;
	private static final int boxWidth_3 = 60; 

	@SuppressWarnings("unused")
	
	public LineGL10(String shikibetsu) {
		super(shikibetsu);
		this.img = new BufferedImage(300, height, BufferedImage.TYPE_4BYTE_ABGR);
		this.graphics = this.img.createGraphics();
		this.graphics.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
		this.graphics.setColor(Color.BLACK);
	}

	@Override
	public BufferedImage getImage() {
		this.graphics.dispose();
		return this.img;
	} 

	@Override
	public void setNo(int... no) {
		int x;
		int y;
		switch (this.shikibetsu) {
		case TANSHO:
		case FUKUSHO:
			this.graphics.setColor(Color.BLACK);
			this.graphics.setStroke(new BasicStroke(2));
			this.graphics.drawRect(ST2_1, 0, boxWidth, boxHeight);
			this.graphics.setFont(noFont);
			x = Line.getX(ST2_1, boxWidth, String.valueOf(no[0]), this.graphics.getFontMetrics());
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.drawString(String.valueOf(no[0]), x, y);   
			break;
		case 	WAKUREN:
			this.graphics.setColor(Color.BLACK);
			this.graphics.setStroke(new BasicStroke(2));
			this.graphics.fillRect(ST2_1, 0, boxWidth, boxHeight);
			this.graphics.setFont(noFont);
			x = Line.getX(ST2_1, boxWidth, String.valueOf(no[0]), this.graphics.getFontMetrics());
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.setColor(Color.WHITE);
			this.graphics.drawString(String.valueOf(no[0]), x, y);   

			this.graphics.setColor(Color.BLACK);
			this.graphics.setStroke(new BasicStroke(2));
			this.graphics.fillRect(ST2_2, 0, boxWidth, boxHeight);
			this.graphics.setFont(noFont);
			x = Line.getX(ST2_2, boxWidth, String.valueOf(no[1]), this.graphics.getFontMetrics());
			this.graphics.setColor(Color.WHITE);
			this.graphics.drawString(String.valueOf(no[1]), x, y);   

			this.graphics.setColor(Color.BLACK);
			this.graphics.setFont(blankFont);
			x = Line.getX(boxWidth,  ST2_2 - boxWidth, "-", this.graphics.getFontMetrics());
//			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.drawString("-", x, y);   
			
			break;
			
		case UMAREN:
		case UMATAN:
		case WIDE:
			this.graphics.setColor(Color.BLACK);
			this.graphics.setStroke(new BasicStroke(2));
			this.graphics.drawRect(ST2_1, 0, boxWidth, boxHeight);
			this.graphics.setFont(noFont);
			x = Line.getX(ST2_1, boxWidth, String.valueOf(no[0]), this.graphics.getFontMetrics());
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.drawString(String.valueOf(no[0]), x, y);   

			this.graphics.setStroke(new BasicStroke(2));
			this.graphics.drawRect(ST2_2, 0, boxWidth, boxHeight);
			this.graphics.setFont(noFont);
			x = Line.getX(ST2_2, boxWidth, String.valueOf(no[1]), this.graphics.getFontMetrics());
			this.graphics.drawString(String.valueOf(no[1]), x, y);   

			switch(shikibetsu) {
			case UMATAN: 
				this.graphics.setFont(blankFont.deriveFont(x0p4y1p5));
				x = Line.getX(boxWidth,  ST2_2 - boxWidth, "▶", this.graphics.getFontMetrics());
				y = Line.getY(0, boxHeight, this.graphics.getFontMetrics()) - boxHeight * 1 / 10;
				this.graphics.drawString("▶", x, y);   
				break;
			case WIDE:
				this.graphics.setFont(blankFont.deriveFont(x0p5y0p3));
				x = Line.getX(boxWidth,  ST2_2 - boxWidth, "◆", this.graphics.getFontMetrics());
				y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
				this.graphics.drawString("◆", x, y);   
				break;
			default :
				this.graphics.setFont(blankFont);
				x = Line.getX(boxWidth,  ST2_2 - boxWidth, "-", this.graphics.getFontMetrics());
//				y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
				this.graphics.drawString("-", x, y);   
			}
			
			break;
		case TRI_RENFUKU:
		case TRI_RENTAN:
			this.graphics.setColor(Color.BLACK);
			this.graphics.setStroke(new BasicStroke(2));
			this.graphics.drawRect(ST3_1, 0, boxWidth_3, boxHeight);
			this.graphics.setFont(noFont.deriveFont(x0p8));
			x = Line.getX(ST3_1, boxWidth_3, String.valueOf(no[0]), this.graphics.getFontMetrics());
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.drawString(String.valueOf(no[0]), x, y);   

			this.graphics.setStroke(new BasicStroke(2));
			this.graphics.drawRect(ST3_2, 0, boxWidth_3, boxHeight);
			this.graphics.setFont(noFont.deriveFont(x0p8));
			x = Line.getX(ST3_2, boxWidth_3, String.valueOf(no[1]), this.graphics.getFontMetrics());
			this.graphics.drawString(String.valueOf(no[1]), x, y);   

			this.graphics.setStroke(new BasicStroke(2));
			this.graphics.drawRect(ST3_3, 0, boxWidth_3, boxHeight);
			this.graphics.setFont(noFont.deriveFont(x0p8));
			x = Line.getX(ST3_3, boxWidth_3, String.valueOf(no[2]), this.graphics.getFontMetrics());
			this.graphics.drawString(String.valueOf(no[2]), x, y);   

			switch(shikibetsu) {
			case TRI_RENTAN: 
				this.graphics.setFont(blankFont.deriveFont(x0p4y1p5));
				x = Line.getX(boxWidth_3,  ST3_2 - boxWidth_3, "▶", this.graphics.getFontMetrics());
				y = Line.getY(0, boxHeight, this.graphics.getFontMetrics()) - boxHeight * 1 / 10;
				this.graphics.drawString("▶", x, y);   

				x = Line.getX(ST3_2 + boxWidth_3,  ST3_3 - (ST3_2 + boxWidth_3), "▶", this.graphics.getFontMetrics());
				y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
				this.graphics.drawString("▶", x, y);   
				break;
			default :
				this.graphics.setFont(blankFont);
				x = Line.getX(boxWidth_3,  ST3_2 - boxWidth_3, "-", this.graphics.getFontMetrics());
//				y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
				this.graphics.drawString("-", x, y);   

				x = Line.getX(ST3_2 + boxWidth_3,  ST3_3 - (ST3_2 + boxWidth_3), "-", this.graphics.getFontMetrics());
//				y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
				this.graphics.drawString("-", x, y);   
				break;
			}
			
			break;
		}
	}

	@Override
	public void setStar() {
		int x;
		int y;
		switch (this.shikibetsu) {
		case 	WAKUREN:
			this.graphics.setColor(Color.BLACK);
			this.graphics.setFont(blankFont.deriveFont(noFontSize));
			x = Line.getX(ST2_1, boxWidth, "★", this.graphics.getFontMetrics());
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.drawString("★", x, y);   

			x = Line.getX(ST2_2, boxWidth, "★", this.graphics.getFontMetrics());
			this.graphics.drawString("★", x, y);   

			this.graphics.setFont(noFont);
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.setFont(blankFont);
			x = Line.getX(boxWidth,  ST2_2 - boxWidth, "-", this.graphics.getFontMetrics());
//			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.drawString("-", x, y);   
			
			break;
			
		case UMAREN:
		case UMATAN:
		case WIDE:
			this.graphics.setColor(Color.BLACK);
			this.graphics.setFont(blankFont.deriveFont(noFontSize));
			x = Line.getX(ST2_1, boxWidth, "☆", this.graphics.getFontMetrics());
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.drawString("☆", x, y);   

			x = Line.getX(ST2_2, boxWidth, "☆", this.graphics.getFontMetrics());
			this.graphics.drawString("☆", x, y);   

			switch(shikibetsu) {
			case UMATAN: 
				this.graphics.setFont(blankFont.deriveFont(x0p4y1p5));
				x = Line.getX(boxWidth,  ST2_2 - boxWidth, "▶", this.graphics.getFontMetrics());
				y = Line.getY(0, boxHeight, this.graphics.getFontMetrics()) - boxHeight * 1 / 10;
				this.graphics.drawString("▶", x, y);   
				break;
			case WIDE:
				this.graphics.setFont(blankFont.deriveFont(x0p5y0p3));
				x = Line.getX(boxWidth,  ST2_2 - boxWidth, "◆", this.graphics.getFontMetrics());
				y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
				this.graphics.drawString("◆", x, y);   
				break;
			default :
				this.graphics.setFont(blankFont);
				x = Line.getX(boxWidth,  ST2_2 - boxWidth, "-", this.graphics.getFontMetrics());
//				y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
				this.graphics.drawString("-", x, y);   
				break;
			}
			break;

		case TRI_RENFUKU:
		case TRI_RENTAN:
			this.graphics.setColor(Color.BLACK);
			this.graphics.setFont(blankFont.deriveFont(noFontSize));
			x = Line.getX(ST3_1, boxWidth_3, "☆", this.graphics.getFontMetrics());
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.drawString("☆", x, y);   

			x = Line.getX(ST3_2, boxWidth_3, "☆", this.graphics.getFontMetrics());
			this.graphics.drawString("☆", x, y);   

			x = Line.getX(ST3_3, boxWidth_3, "☆", this.graphics.getFontMetrics());
			this.graphics.drawString("☆", x, y);   

			switch(shikibetsu) {
			case TRI_RENTAN: 
				this.graphics.setFont(blankFont.deriveFont(x0p4y1p5));
				x = Line.getX(boxWidth_3,  ST3_2 - boxWidth_3, "▶", this.graphics.getFontMetrics());
				y = Line.getY(0, boxHeight, this.graphics.getFontMetrics()) - boxHeight * 1 / 10;
				this.graphics.drawString("▶", x, y);   

				x = Line.getX(ST3_2 + boxWidth_3,  ST3_3 - (ST3_2 + boxWidth_3), "▶", this.graphics.getFontMetrics());
				y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
				this.graphics.drawString("▶", x, y);   
				break;
			default :
				this.graphics.setFont(blankFont);
				x = Line.getX(boxWidth_3,  ST3_2 - boxWidth_3, "-", this.graphics.getFontMetrics());
				y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
				this.graphics.drawString("-", x, y);   

				x = Line.getX(ST3_2 + boxWidth_3,  ST3_3 - (ST3_2 + boxWidth_3), "-", this.graphics.getFontMetrics());
				y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
				this.graphics.drawString("-", x, y);   
				break;
			}
			break;
		}
	}
	
}
