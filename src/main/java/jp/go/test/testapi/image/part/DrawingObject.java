package jp.go.test.testapi.image.part;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;

public class DrawingObject {
	Graphics2D graphics;
	
	private int strTop;
	private int strLeft;
	private int top;
	private int left;
	private int height;
	private int width;
	private String str;
	private Font font;
	private BasicStroke basicStroke;
	private Color color;
	private boolean isDrawStr;
	private boolean isDrawBox;
	public boolean isStar;
	
	public DrawingObject() {
	}

	public DrawingObject(Graphics2D graphics) {
		this.graphics = graphics;
	}

	public DrawingObject(Graphics2D graphics, Font font) {
		this.graphics = graphics;
		this.font = font;
	}

	public DrawingObject(Graphics2D graphics, Font font, Color color) {
		this.graphics = graphics;
		this.font = font;
		this.color = color;
	}

	public DrawingObject(Graphics2D graphics, Font font, BasicStroke basicStroke) {
		this.graphics = graphics;
		this.font = font;
		this.basicStroke = basicStroke;
	}

	public DrawingObject(Graphics2D graphics, BasicStroke basicStroke, Color color) {
		this.graphics = graphics;
		this.basicStroke = basicStroke;
		this.color = color;
	}

	public DrawingObject(Graphics2D graphics, Font font, BasicStroke basicStroke, Color color) {
		this.graphics = graphics;
		this.font = font;
		this.basicStroke = basicStroke;
		this.color = color;
	}

	public void setGraphics(Graphics2D graphics) {
		this.graphics = graphics;
	}

	public void setString(String str, int left, int top) {
		this.str = str;
		this.strTop = top;
		this.strLeft = left;
		this.isDrawStr = true;
	}
	
	public void setString(String str) {
		this.str = str;
		this.isDrawStr = true;
	}

	public void setPosition(int left, int top) {
		this.strTop = top;
		this.strLeft = left;
	}
	public void setPosition(int a) {
		this.graphics.setFont(this.font);
		int offset = a == 1 ? this.height * 9 / 10 : this.height * 4 / 5;
		this.strTop = this.top + offset;
		this.strLeft = this.getX(this.left, this.width, this.str, this.graphics.getFontMetrics());
	}
	public void updatePosition(int left, int width, int top) {
		this.graphics.setFont(this.font);
		this.strLeft = this.getX(left, width, this.str, this.graphics.getFontMetrics());
		this.strTop = top;
	}
	private int getX(int x, int w, String val, FontMetrics metrix) {
		int width = metrix.stringWidth(val);
		return x + (w - width) / 2; 
	}
	private int getY(int y, int h, FontMetrics metrix) {
		int height = metrix.getAscent() - metrix.getDescent();
		return y + h - (h - height) / 2; 
//		return y + height;
	}

	public void setFont(Font font) {
		this.font = font;
	}
	public void deriveFont(AffineTransform affineTransform) {
		this.font = this.font.deriveFont(affineTransform);
	}

	public void setColor(Color color) {
		this.color = color;
	}
	
	public void setBox(int left, int top, int width, int height) {
		this.left = left;
		this.top = top;
		this.width = width;
		this.height = height;
		this.isDrawBox = true;
	}

	public void setStroke(BasicStroke basicStroke) {
		this.basicStroke = basicStroke;
	}
	
	public int draw() {
		if (this.color != null ) {
			this.graphics.setColor(this.color);
		}

		if (isDrawBox && !isStar) {
			if (this.basicStroke != null) {
				this.graphics.setStroke(this.basicStroke);
			}
			this.graphics.drawRect(this.left, this.top, this.width, this.height);
		}
		
		if (isDrawStr) {
			if (this.font != null) {
				if (this.str.length() > 1) {
					this.graphics.setFont(this.font.deriveFont(AffineTransform.getScaleInstance(.7, 1d)));
				} else {
					this.graphics.setFont(this.font);
				}
			}
			
			int x = getX(this.left, this.width, this.str, this.graphics.getFontMetrics());
			int y = getY(this.top, this.height, this.graphics.getFontMetrics());
			this.graphics.drawString(this.str, x, y); 
			return this.strLeft+ this.graphics.getFontMetrics().stringWidth(this.str);
		}
		
		return this.left + this.width;
		
	}
	public int Fill() {
		if (this.color != null ) {
			this.graphics.setColor(this.color);
		}

		if (isDrawBox && !isStar) {
			if (this.basicStroke != null) {
				this.graphics.setStroke(this.basicStroke);
			}
			this.graphics.setColor(Color.BLACK);
			this.graphics.fillRect(this.left, this.top, this.width, this.height);
		}
		
		if (isDrawStr) {
			if (this.font != null) {
				if (this.str.length() > 1) {
					this.graphics.setFont(this.font.deriveFont(AffineTransform.getScaleInstance(.7, 1d)));
				} else {
					this.graphics.setFont(this.font);
				}
			}

			this.graphics.setColor(isStar ? Color.BLACK : Color.WHITE);
			int x = getX(this.left, this.width, this.str, this.graphics.getFontMetrics());
			int y = getY(this.top, this.height, this.graphics.getFontMetrics());
			this.graphics.drawString(this.str, x, y); 
			return this.strLeft+ this.graphics.getFontMetrics().stringWidth(this.str);
		}
		
		return this.left + this.width;
		
	}
	public void setNon() {
		this.isDrawStr = false;
		this.isDrawBox = false;
	}
	public String getStr() {
		return this.str;
	}
	public void setStar() {
		this.setString( "☆");
		this.isStar = true;
	}
	public void setFillStar() {
		this.setString( "★");
		this.isStar = true;
	}

	public static DrawingObject getStar() {
		DrawingObject obj = new DrawingObject();
		obj.setString("☆");
		obj.isStar = true;
		return obj;
	}
}
