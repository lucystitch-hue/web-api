package jp.go.test.testapi.image.part;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.text.NumberFormat;

public class LineGL implements Line{

	protected static final int height = 60; 
	protected static final int boxWidth = 90; 
	protected static final int boxHeight = 60; 
	protected static final int noFontSize = 50; 
	private BufferedImage img;
	private Graphics2D graphics;
	protected Font blankFont = new Font("Noto Serif CJK",Font.PLAIN,boxHeight);
	protected Font noFont = new Font("Test_font",Font.PLAIN,noFontSize).deriveFont(x1p5);
	protected Font nameFont = new Font("IBM Plex Sans JP",Font.BOLD,noFontSize).deriveFont(x0p7);;

	@SuppressWarnings("unused")
	protected String shikibetsu;
	protected NumberFormat ft = NumberFormat.getNumberInstance();
	
	public LineGL(String shikibetsu) {
		this.shikibetsu = shikibetsu;
		this.img = new BufferedImage(600, height, BufferedImage.TYPE_4BYTE_ABGR);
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
			this.graphics.drawRect(0, 0, boxWidth, boxHeight);
			this.graphics.setFont(noFont);
			x = Line.getX(0, boxWidth, String.valueOf(no[0]), this.graphics.getFontMetrics());
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.drawString(String.valueOf(no[0]), x, y);   
			break;
		case 	WAKUREN:
			this.graphics.setColor(Color.BLACK);
			this.graphics.setStroke(new BasicStroke(2));
			this.graphics.fillRect(0, 0, boxWidth, boxHeight);
			this.graphics.setFont(noFont);
			x = Line.getX(0, boxWidth, String.valueOf(no[0]), this.graphics.getFontMetrics());
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.setColor(Color.WHITE);
			this.graphics.drawString(String.valueOf(no[0]), x, y);   

			this.graphics.setColor(Color.BLACK);
			this.graphics.setStroke(new BasicStroke(2));
			this.graphics.fillRect(270, 0, boxWidth, boxHeight);
			this.graphics.setFont(noFont);
			x = Line.getX(270, boxWidth, String.valueOf(no[1]), this.graphics.getFontMetrics());
			this.graphics.setColor(Color.WHITE);
			this.graphics.drawString(String.valueOf(no[1]), x, y);   

			this.graphics.setColor(Color.BLACK);
			this.graphics.setFont(blankFont);
			x = Line.getX(boxWidth,  270 - boxWidth, "-", this.graphics.getFontMetrics());
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.drawString("-", x, y);   
			
			break;
			
		case UMAREN:
		case UMATAN:
		case WIDE:
			this.graphics.setColor(Color.BLACK);
			this.graphics.setStroke(new BasicStroke(2));
			this.graphics.drawRect(0, 0, boxWidth, boxHeight);
			this.graphics.setFont(noFont);
			x = Line.getX(0, boxWidth, String.valueOf(no[0]), this.graphics.getFontMetrics());
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.drawString(String.valueOf(no[0]), x, y);   

			this.graphics.setStroke(new BasicStroke(2));
			this.graphics.drawRect(270, 0, boxWidth, boxHeight);
			this.graphics.setFont(noFont);
			x = Line.getX(270, boxWidth, String.valueOf(no[1]), this.graphics.getFontMetrics());
			this.graphics.drawString(String.valueOf(no[1]), x, y);   

			switch(shikibetsu) {
			case UMATAN: 
				this.graphics.setFont(blankFont.deriveFont(x0p4y1p5));
				x = Line.getX(boxWidth,  270 - boxWidth, "▶", this.graphics.getFontMetrics());
				y = Line.getY(0, boxHeight, this.graphics.getFontMetrics()) - boxHeight * 1 / 10;
				this.graphics.drawString("▶", x, y);   
				break;
			case WIDE:
				this.graphics.setFont(blankFont.deriveFont(x0p8y0p4));
				x = Line.getX(boxWidth,  270 - boxWidth, "◆", this.graphics.getFontMetrics());
				y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
				this.graphics.drawString("◆", x, y);   
				break;
			default :
				this.graphics.setFont(blankFont);
				x = Line.getX(boxWidth,  270 - boxWidth, "-", this.graphics.getFontMetrics());
				y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
				this.graphics.drawString("-", x, y);   
			}
			
			break;
		case TRI_RENFUKU:
		case TRI_RENTAN:
			this.graphics.setColor(Color.BLACK);
			this.graphics.setStroke(new BasicStroke(2));
			this.graphics.drawRect(0, 0, boxWidth, boxHeight);
			this.graphics.setFont(noFont);
			x = Line.getX(0, boxWidth, String.valueOf(no[0]), this.graphics.getFontMetrics());
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.drawString(String.valueOf(no[0]), x, y);   

			this.graphics.setStroke(new BasicStroke(2));
			this.graphics.drawRect(135, 0, boxWidth, boxHeight);
			this.graphics.setFont(noFont);
			x = Line.getX(135, boxWidth, String.valueOf(no[1]), this.graphics.getFontMetrics());
			this.graphics.drawString(String.valueOf(no[1]), x, y);   

			this.graphics.setStroke(new BasicStroke(2));
			this.graphics.drawRect(270, 0, boxWidth, boxHeight);
			this.graphics.setFont(noFont);
			x = Line.getX(270, boxWidth, String.valueOf(no[2]), this.graphics.getFontMetrics());
			this.graphics.drawString(String.valueOf(no[2]), x, y);   

			switch(shikibetsu) {
			case TRI_RENTAN: 
				this.graphics.setFont(blankFont.deriveFont(x0p4y1p5));
				x = Line.getX(boxWidth,  135 - boxWidth, "▶", this.graphics.getFontMetrics());
				y = Line.getY(0, boxHeight, this.graphics.getFontMetrics()) - boxHeight * 1 / 10;
				this.graphics.drawString("▶", x, y);   

				x = Line.getX(135 + boxWidth,  270 - (135 + boxWidth), "▶", this.graphics.getFontMetrics());
				this.graphics.drawString("▶", x, y);   
				break;
			default :
				this.graphics.setFont(blankFont);
				x = Line.getX(boxWidth,  135 - boxWidth, "-", this.graphics.getFontMetrics());
				y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
				this.graphics.drawString("-", x, y);   

				x = Line.getX(135 + boxWidth,  270 - (135 + boxWidth), "-", this.graphics.getFontMetrics());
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
		case TANSHO:
		case FUKUSHO:
			this.graphics.setColor(Color.BLACK);
			this.graphics.setFont(blankFont.deriveFont(noFontSize));
			x = Line.getX(0, boxWidth, "☆", this.graphics.getFontMetrics());
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.drawString("☆", x, y);   
	
			this.graphics.setFont(blankFont.deriveFont(x0p5));
			this.graphics.drawString("☆☆☆☆☆☆☆☆☆☆☆☆", boxWidth + 10, y); 
			break;
		case 	WAKUREN:
			this.graphics.setColor(Color.BLACK);
			this.graphics.setFont(blankFont.deriveFont(noFontSize));
			x = Line.getX(0, boxWidth, "★", this.graphics.getFontMetrics());
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.drawString("★", x, y);   

			x = Line.getX(270, boxWidth, "★", this.graphics.getFontMetrics());
			this.graphics.drawString("★", x, y);   

			this.graphics.setFont(blankFont);
			x = Line.getX(boxWidth,  270 - boxWidth, "-", this.graphics.getFontMetrics());
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.drawString("-", x, y);   
			
			break;
			
		case UMAREN:
		case UMATAN:
		case WIDE:
			this.graphics.setColor(Color.BLACK);
			this.graphics.setFont(blankFont.deriveFont(noFontSize));
			x = Line.getX(0, boxWidth, "☆", this.graphics.getFontMetrics());
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.drawString("☆", x, y);   

			x = Line.getX(270, boxWidth, "☆", this.graphics.getFontMetrics());
			this.graphics.drawString("☆", x, y);   

			switch(shikibetsu) {
			case UMATAN: 
				this.graphics.setFont(blankFont.deriveFont(x0p4y1p5));
				x = Line.getX(boxWidth,  270 - boxWidth, "▶", this.graphics.getFontMetrics());
				y = Line.getY(0, boxHeight, this.graphics.getFontMetrics()) - boxHeight * 1 / 10;
				this.graphics.drawString("▶", x, y);   
				break;
			case WIDE:
				this.graphics.setFont(blankFont.deriveFont(x0p8y0p4));
				x = Line.getX(boxWidth,  270 - boxWidth, "◆", this.graphics.getFontMetrics());
				y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
				this.graphics.drawString("◆", x, y);   
				break;
			default :
				this.graphics.setFont(blankFont);
				x = Line.getX(boxWidth,  270 - boxWidth, "-", this.graphics.getFontMetrics());
				y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
				this.graphics.drawString("-", x, y);   
				break;
			}
			break;

		case TRI_RENFUKU:
		case TRI_RENTAN:
			this.graphics.setColor(Color.BLACK);
			this.graphics.setFont(blankFont.deriveFont(noFontSize));
			x = Line.getX(0, boxWidth, "☆", this.graphics.getFontMetrics());
			y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.drawString("☆", x, y);   

			x = Line.getX(135, boxWidth, "☆", this.graphics.getFontMetrics());
			this.graphics.drawString("☆", x, y);   

			x = Line.getX(270, boxWidth, "☆", this.graphics.getFontMetrics());
			this.graphics.drawString("☆", x, y);   

			switch(shikibetsu) {
			case TRI_RENTAN: 
				this.graphics.setFont(blankFont.deriveFont(x0p4y1p5));
				x = Line.getX(boxWidth,  135 - boxWidth, "▶", this.graphics.getFontMetrics());
				y = Line.getY(0, boxHeight, this.graphics.getFontMetrics()) - boxHeight * 1 / 10;
				this.graphics.drawString("▶", x, y);   

				x = Line.getX(135 + boxWidth,  270 - (135 + boxWidth), "▶", this.graphics.getFontMetrics());
				this.graphics.drawString("▶", x, y);   
				break;
			default :
				this.graphics.setFont(blankFont);
				x = Line.getX(boxWidth,  135 - boxWidth, "-", this.graphics.getFontMetrics());
				y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
				this.graphics.drawString("-", x, y);   

				x = Line.getX(135 + boxWidth,  270 - (135 + boxWidth), "-", this.graphics.getFontMetrics());
				y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
				this.graphics.drawString("-", x, y);   
				break;
			}
			break;
		}
	}
	
	@Override
	public void setName(String name) {
		switch (this.shikibetsu) {
		case TANSHO:
		case FUKUSHO:
			this.graphics.setFont(nameFont);
			int y = Line.getY(0, boxHeight, this.graphics.getFontMetrics());
			this.graphics.drawString(name, boxWidth + 10, y); 
			break;
		}
	}

	@Override
	public void setAmt(int amt) {
	}

}
