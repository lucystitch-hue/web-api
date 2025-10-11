package jp.go.test.testapi.image.part;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

public class Formation {
	protected int imageWidth;
	protected int imageHeight;
	protected int spaceX = 10;
	protected int spaceY = 10;
	protected int yohakuX = 2;
	protected int yohakuY = 2;
	protected Font noFont;
	protected Font starFont;

	protected BufferedImage img;
	protected Graphics2D graphics;
	protected DrawingObject[][] boxes;
	protected int w;
	protected int h;
	private int max = 18;
	
	public void setMax( int max) {
		this.max = max;
	}

	public Formation(int x, int y) {
		this.imageWidth = x;
		this.imageHeight = y;
	}

	public void setYohaku(int x, int y, int yohakuX, int yohakuY) {
		this.spaceX = x;
		this.spaceY = y;
		this.yohakuX = yohakuX;
		this.yohakuY= yohakuY;
	}
	
	public void setup(int x, int y) {
		this.img = new BufferedImage(imageWidth, imageHeight, BufferedImage.TYPE_4BYTE_ABGR);
		this.graphics = this.img.createGraphics();
		w = (imageWidth - (2 * yohakuX) - (spaceX * (x - 1))) / x;
		h = (imageHeight - (2 * yohakuY) - (spaceY * (y - 1))) / y;
		boxes = new  DrawingObject[y][x];
		noFont = new Font("Test_font",Font.PLAIN,h);
		starFont =  new Font("Noto Serif CJK",Font.PLAIN,w);
		int offsetY = yohakuY;
		for (int i = 0; i < y; i++) {
			int offsetX = yohakuX;
			for (int j = 0; j < x; j++) {
				boxes[i][j] = new DrawingObject(graphics, noFont ,new BasicStroke(1), Color.BLACK);
				boxes[i][j].setBox(offsetX, offsetY, w, h);
				offsetX += w + spaceX;
			}
			offsetY += h + spaceY;
		}
	}

	public void setValues(int[] values) {
		int k = 0;
		for (int i = 0; i < boxes.length; i++) {
			for (int j = 0; j < boxes[i].length; j++) {
				if (k < values.length) {
					boxes[i][j].setString(String.valueOf(values[k]));
				} else {
					if (k >= max) {
						boxes[i][j].setNon();
					} else {
						boxes[i][j].setStar();
						boxes[i][j].setFont(this.starFont);
					}
				}
				k++;
			}
		}
	}
	
	public BufferedImage getImage() {
		this.graphics.dispose();
		return this.img;
	} 

	public void drowImage() {
		for (int i = 0; i < boxes.length; i++) {
			for (int j = 0; j < boxes[i].length; j++) {
				boxes[i][j].draw();
			}
		}
	}
}
