package jp.go.test.testapi.image.part;

import java.awt.FontMetrics;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;

public interface Line {
	static final String TANSHO = "1";
	static final String FUKUSHO = "2";
	static final String WAKUREN = "3";
	static final String UMAREN = "5";
	static final String UMATAN = "6";
	static final String WIDE = "7";
	static final String TRI_RENFUKU = "8";
	static final String TRI_RENTAN = "9";
	static final String GANBARE = "G";
	static final String URAARI = "U";

	static AffineTransform x0p5 = AffineTransform.getScaleInstance(.5, 1d);
	static AffineTransform x0p7 = AffineTransform.getScaleInstance(.7, 1d);
	static AffineTransform x0p8 = AffineTransform.getScaleInstance(.8, 1d);
	static AffineTransform y0p5 = AffineTransform.getScaleInstance(1d, .5);
	static AffineTransform x1p5 = AffineTransform.getScaleInstance(1.5, 1d);
//	static AffineTransform x0p5y1p5 = AffineTransform.getScaleInstance(.5, 1.5);
	static AffineTransform x0p4y1p5 = AffineTransform.getScaleInstance(.4, 1.5);
	static AffineTransform x0p8y0p4 = AffineTransform.getScaleInstance(.8, .4);
//	static AffineTransform x0p8y0p3 = AffineTransform.getScaleInstance(.5, .25);
	static AffineTransform x0p5y2 = AffineTransform.getScaleInstance(0.5, 2d);
	static AffineTransform x0p4y1p8 = AffineTransform.getScaleInstance(0.4, 1.8);
	static AffineTransform x1p2 = AffineTransform.getScaleInstance(1.2, 1d);
	static AffineTransform x0p5y0p3 = AffineTransform.getScaleInstance(.5, .3);
	
	
	static Line getInstance(int times, String shikibetsu) {
		switch (shikibetsu) {
		case TANSHO:
		case FUKUSHO:
		case GANBARE:
			return new Line1(times, shikibetsu);
		case WAKUREN:
		case UMAREN:
		case UMATAN:
		case WIDE:
		case URAARI:
			return new Line2(times, shikibetsu);
		case TRI_RENFUKU:
		case TRI_RENTAN:
			return new Line3(times, shikibetsu);
		default:
			return null;
			//			return new Line1(times, shikibetsu);
		}
	}

	static int getX(int x, int w, String val, FontMetrics metrix) {
		int width = metrix.stringWidth(val);
		return x + (w - width) / 2; 
	}
	static  int getY(int y, int h, FontMetrics metrix) {
		int height = metrix.getAscent() - metrix.getDescent();
		return y + h - (h - height) / 2; 
	}

	static  int getY2(int y, int h, FontMetrics metrix) {
		return y + h - metrix.getDescent();
	}

	BufferedImage getImage();
	void setNo(int ... no);
	void setName(String name);
	void setStar();
	void setAmt(int amt);
}
