package jp.go.test.testapi.image.layout;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Hashtable;
import java.util.List;

import javax.imageio.ImageIO;

import org.springframework.core.io.ClassPathResource;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

import jp.go.test.testapi.bean.baken.BetBean;

public abstract class BakenImage {
	
	protected static final String IMAGEPATH = "static/images/";
	protected static final String fileName = "baken_layout.png";
	protected static final String QR_CODE = "baken_qr_code.png";
	protected static final String TANSHO = "1";
	protected static final String FUKUSHO = "2";
	protected static final String WAKUREN = "3";
	protected static final String UMAREN = "5";
	protected static final String UMATAN = "6";
	protected static final String WIDE = "7";
	protected static final String RENFUKU = "8";
	protected static final String RENTAN = "9";
	protected static final String GANBARE = "G";
	protected static final String URAARI = "U";
	protected BufferedImage img;
	protected Graphics2D graphics;
	protected Font dateNumFont = new Font("IBM Plex Sans JP",Font.PLAIN,50);
	protected Font kaisaiDateFont = new Font("shippori mincho",Font.PLAIN,40);
	protected Font dateFont = new Font("Zen Old Mincho",Font.PLAIN,50);
	protected Font placeFont = new Font("Zen Old Mincho",Font.BOLD,80);
	protected Font raceNumFont = new Font("Rajdhani",Font.PLAIN,55);
	protected Font raceFont = new Font("Noto Serif CJK",Font.BOLD,65);
	protected Font raceNameFont = new Font("shippori mincho",Font.PLAIN,55);
	protected Font noFont = new Font("Test_font",Font.PLAIN,60);
	protected Font noFontS = new Font("Test_font",Font.PLAIN,45);
	protected Font starFont = new Font("Noto Serif CJK",Font.PLAIN,65);
	protected Font totalFont = new Font("Test_font",Font.PLAIN,70);
	protected Font yenFont = new Font("Zen Old Mincho",Font.PLAIN,35);
	protected Font multiFont = new Font("IBM Plex Sans JP",Font.BOLD,55);
//	protected Font nameFont = new Font("Zen Old Mincho",Font.PLAIN,65);
	protected Font stdNumFont = new Font("IBM Plex Sans JP",Font.PLAIN,36);
	protected Font stdFont = new Font("Noto Serif CJK",Font.PLAIN,35);
	protected Font gradeFont =new Font("shippori mincho",Font.PLAIN,45);
	protected Font kaiFont = new Font("shippori mincho",Font.PLAIN,45);
	protected Font maxFont = new Font("Noto Serif CJK",Font.PLAIN,90);
	protected Font smallFont = new Font("Arial",Font.PLAIN,20);
	protected AffineTransform x0p5 = AffineTransform.getScaleInstance(.5, 1d);
	protected AffineTransform x0p7 = AffineTransform.getScaleInstance(.7, 1d);
	protected AffineTransform x0p8 = AffineTransform.getScaleInstance(.8, 1d);
	protected AffineTransform x2 = AffineTransform.getScaleInstance(2.0, 1d);
	protected AffineTransform x1p8y2p3 = AffineTransform.getScaleInstance(1.8, 2.3);
	protected AffineTransform x1p2y2p3 = AffineTransform.getScaleInstance(1.2, 2.3);
	protected AffineTransform x0p7y1p2 = AffineTransform.getScaleInstance(.7, 1.2);
	protected AffineTransform x0p8y0p5 = AffineTransform.getScaleInstance(.8, .5);
	protected AffineTransform y0p5 = AffineTransform.getScaleInstance(1d, .5);
	protected AffineTransform y0p7 = AffineTransform.getScaleInstance(1d, .7);
	protected AffineTransform y2 = AffineTransform.getScaleInstance(1d, 2.0);
	protected AffineTransform y1p5 = AffineTransform.getScaleInstance(1d, 1.5);
	
	protected String shikibetsu;
	
	public BakenImage() {
		
		boolean isLoadImage = false;
		try {
			ClassPathResource resource = new ClassPathResource(IMAGEPATH + fileName);
			this.img = ImageIO.read(resource.getFile());
			isLoadImage = true;
		} catch (Throwable e) {
			this.img = new BufferedImage(1200, 747, BufferedImage.TYPE_4BYTE_ABGR);
		}
		
		this.graphics = this.img.createGraphics();
		this.graphics.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
		if (!isLoadImage) {
			setBackground();
		}

//		this.graphics.setFont(stdNumFont.deriveFont(x0p7));
//		this.graphics.setColor(Color.BLACK);
//		this.graphics.drawString("123456789012 3456789012345 67890123 456789", 315, 695); 
//
	}

	public abstract void setKind(String shikibetsu);
	public abstract void setLine(List<BetBean> bets, String shikibetsu);
	public abstract void setBox(int[] no1, int[] no2, int[] no3);
	
	protected String toZenkaku(String s) {
		StringBuilder sb = new StringBuilder(s);
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if (0x30 <= c && c <= 0x39) {
				sb.setCharAt(i, (char) (c + 0xFEE0));
			}
		}
		return sb.toString();
	}	

	private void setBackground() {
		this.graphics.setColor(new Color(250,251,245));
		this.graphics.fillRect(0, 0, 1200, 747);
		this.graphics.setColor(new Color(193,237,224));
		this.graphics.fillRect(286, 0, 100, 747);
	}

	public void setDate(String nen, String kai, String day) {
		int offset = 0;
		int intKai = Integer.valueOf(kai);
		int intDay = Integer.valueOf(day);
		this.graphics.setColor(Color.BLACK);
		this.graphics.setFont(dateNumFont);
		this.graphics.drawString(nen, 40, 75); //draw text
		offset += graphics.getFontMetrics().stringWidth(nen);
		this.graphics.setFont(dateFont);
		this.graphics.drawString("Year", 40 + offset, 75); //draw text
		offset += graphics.getFontMetrics().stringWidth("Year");
		this.graphics.setFont(dateNumFont);
		this.graphics.drawString(String.valueOf(intKai), 40 + offset, 75); //draw text
		offset += graphics.getFontMetrics().stringWidth(String.valueOf(intKai));
		this.graphics.setFont(dateFont);
		this.graphics.drawString("Round", 40 + offset, 75); //draw text
		offset += graphics.getFontMetrics().stringWidth("Round");
		this.graphics.setFont(dateNumFont);
		this.graphics.drawString(String.valueOf(intDay), 40 + offset, 75); //draw text
		offset += graphics.getFontMetrics().stringWidth(String.valueOf(intDay));
		this.graphics.setFont(dateFont);
		this.graphics.drawString("Day", 40 + offset, 75); //draw text
	}

	public void setPlace(String place) {
		int offset = 40;
		this.graphics.setFont(placeFont);
		this.graphics.setColor(Color.BLACK);
		for (int i = 0; i < place.length(); i++) {
			this.graphics.drawString(place.substring(i, i + 1), offset, 165); //draw text
			offset += graphics.getFontMetrics().stringWidth(String.valueOf(place.substring(i, i + 1))) + 30;
		}
	}

	protected int getX(int x, int w, String val, FontMetrics metrix) {
		int width = metrix.stringWidth(val);
		return x + (w - width) / 2; 
	}
	protected int getY(int y, int h, FontMetrics metrix) {
		int height = metrix.getAscent() - metrix.getDescent();
		return y + h - (h - height) / 2; 
	}
	
	public void setRace(String raceNo) {
		try {
			ClassPathResource resource = new ClassPathResource(IMAGEPATH + raceNo + ".png");
			BufferedImage img = ImageIO.read(resource.getFile());
			this.graphics.drawImage(img, 40, 177, 200, 97, null);
		} catch (Throwable e) {
		}
		this.graphics.setFont(raceFont.deriveFont(x0p7y1p2));
		this.graphics.setColor(Color.BLACK);
		this.graphics.drawString("Race", 245, 270); 
	}

	public void setKaisaiKbn(String kaisaiKbn) {
		try {
//			2: Alternate 4: Alt-2 6: Alt-3 8: Alt-4
//			1: Cont-4 3: Cont-3 5: Cont-2 7: Continue
			String fileName;
			switch (kaisaiKbn) {
			case "0":
				return;
			case "1":
				fileName = "kei4.png";
				break;
			case "2":
				fileName = "daitai.png";
				break;
			case "3":
				fileName = "kei3.png";
				break;
			case "4":
				fileName = "dai2.png";
				break;
			case "5":
				fileName = "kei2.png";
				break;
			case "6":
				fileName = "dai3.png";
				break;
			case "7":
				fileName = "keizoku.png";
				break;
			case "8":
				fileName = "dai4.png";
				break;
			default:
				return;
			}
			
			ClassPathResource resource = new ClassPathResource(IMAGEPATH + fileName);
			BufferedImage img = ImageIO.read(resource.getFile());
			this.graphics.drawImage(img, 230, 80, 182, 128, null);
		} catch (Throwable e) {
		}
	}

	public void setQrCode(String qrcode) {

		this.graphics.drawImage(getResourceImage(QR_CODE), 40, 290, 176, 176, null);
		this.graphics.drawImage(getResourceImage(QR_CODE), 240, 290, 176, 176, null);
//		System.out.println("QRCODE:[" + qrcode + "][" + qrcode.length() + "]");
//		System.out.println("QRCODE_COMMON:[" + qrcode.substring(0,42) + "]");
//		System.out.println("QRCODE_DETAIL:[" + qrcode.substring(42) + "]");
//		String qrCodeFix = "http://localhost:8080/ ";
//		this.graphics.drawImage(genQRCode(qrcode.substring(0,95)), 40, 290, 176, 176, null);
//		this.graphics.drawImage(genQRCode(qrCodeFix), 40, 290, 176, 176, null);
//		this.graphics.drawImage(genQRCode(qrCodeFix), 240, 290, 176, 176, null);
//		if (qrcode.length() > 190) {
//			this.graphics.drawImage(genQRCode(qrcode.substring(95,190)), 240, 290, 176, 176, null);
//		} else {
//			this.graphics.drawImage(genQRCode(qrcode.substring(95).trim()), 240, 290, 176, 176, null);
//		}
	}
	
	public void setRaceName(String name) {
		this.graphics.setFont(raceNameFont.deriveFont(x0p7));
		this.graphics.setColor(Color.BLACK);
		this.graphics.drawString(name, 40, 590); 
	}

	public void setKai(String kai) {
		if (kai == null || kai.trim().isEmpty() || "000".equals(kai)) {
			return;
		}
		Font kaiFontY1p5 = kaiFont.deriveFont(y1p5);
		this.graphics.setFont(kaiFontY1p5);
		this.graphics.setColor(Color.BLACK);
		this.graphics.drawString("Rd", 40, 540); 
		int offset = this.graphics.getFontMetrics().stringWidth("Rd");
		this.graphics.setFont(kaiFontY1p5);
		int intKai = Integer.parseInt(kai);
		this.graphics.drawString(String.valueOf(intKai), 40+offset, 540); 
		offset += this.graphics.getFontMetrics().stringWidth(String.valueOf(intKai));
		this.graphics.setFont(kaiFontY1p5);
		this.graphics.drawString("th", 40+offset, 540); 
	}

	public void setGrade(String grade) {
		if (grade == null || grade.trim().isEmpty()) {
			return;
		}
		int left = grade.trim().equals("L") ? 40 : 260;
		this.graphics.setFont(gradeFont.deriveFont(y1p5));
		this.graphics.setColor(Color.BLACK);
		this.graphics.drawString("(" + grade + ")", left, 540); 
	}

	public void setShopName(String name) {
		
		int width = 0;
		if (name.startsWith("TEST")) {
			ClassPathResource resource = new ClassPathResource(IMAGEPATH + "test.png");
			try {
				width = 85;
				BufferedImage logo = ImageIO.read(resource.getFile());
				this.graphics.drawImage(logo, 40, 608, width, 34, null);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} else if (name.startsWith("WINS")) {
			ClassPathResource resource = new ClassPathResource(IMAGEPATH + "wins.png");
			try {
				width = 120;
				BufferedImage logo = ImageIO.read(resource.getFile());
				this.graphics.drawImage(logo, 40, 608, width, 34, null);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		String text = name.replace("TEST", "").replace("WINS", ""); 
		String alpha = ""; 
		String kanji = ""; 
		char[] chars = text.toCharArray();
		for (int i = 0; i < chars.length; i++) {
			char c = chars[i];
			if ((c <= '\u007e') || // ASCII characters
					(c == '\u00a5') || // Yen symbol
					(c == '\u203e') || // Tilde symbol
					(c >= '\uff61' && c <= '\uff9f') // Half-width katakana
			) {
				alpha += String.valueOf(c);
			} else {
				kanji += String.valueOf(c);
			}
		}
		
		this.graphics.setFont(kaiFont);
		this.graphics.setColor(Color.BLACK);
		this.graphics.drawString(alpha, 40 + width + 5, 640); 
		int offset = this.graphics.getFontMetrics().stringWidth(alpha);
		this.graphics.setFont(kaiFont);
		this.graphics.drawString(kanji, 40 + width + 5 + offset, 640); 
	}

	public void setDate(String date) {
		if (date.length() < 4) {
			return;
		}
		int offset = 0;

		String mm = date.substring(0,2);
		String MM = toZenkaku(String.valueOf(Integer.valueOf(mm)));
		this.graphics.setFont(kaisaiDateFont);
		this.graphics.setColor(Color.BLACK);
		this.graphics.drawString(MM, 20, 695); 
		FontMetrics fontmetrics = graphics.getFontMetrics();
		offset += fontmetrics.stringWidth(MM);
		this.graphics.setFont(kaisaiDateFont);
		this.graphics.setColor(Color.BLACK);
		this.graphics.drawString("Month", 20+offset, 695); 
		offset += fontmetrics.stringWidth("Month");

		String dd = date.substring(2);
		String DD = toZenkaku(String.valueOf(Integer.valueOf(dd)));
		this.graphics.setFont(kaisaiDateFont);
		this.graphics.setColor(Color.BLACK);
		this.graphics.drawString(DD, 20+offset, 695); 
		offset += fontmetrics.stringWidth(DD);
		this.graphics.setFont(kaisaiDateFont);
		this.graphics.setColor(Color.BLACK);
		this.graphics.drawString("Day", 20+offset, 695); 
	}
	
	public void setTotal(int ttlqty, int ttlAmt) {
		NumberFormat ft = NumberFormat.getNumberInstance();
		String qty = ft.format(ttlqty * 10);
		String qtyStar = "";
		if (qty.length() < 4) {
			qtyStar = "★★★★★★".substring(0,6-qty.length());
		} else if (qty.length() < 7) {
			qtyStar = "★★★★★★".substring(0,7-qty.length());
		}

		this.graphics.setFont(stdFont);
		this.graphics.setColor(Color.BLACK);
		this.graphics.drawString("Total", 450, 670); 
		this.graphics.drawString(qtyStar, 560, 670); 
		int offsetQty =  this.graphics.getFontMetrics().stringWidth(qtyStar);
		this.graphics.setFont(totalFont.deriveFont(y0p5));
		this.graphics.drawString(qty, 560+offsetQty, 670); 
		offsetQty +=  this.graphics.getFontMetrics().stringWidth(qty);
		this.graphics.setFont(yenFont);
		this.graphics.drawString("Tickets", 560+offsetQty, 670); 
		
		String amt = ft.format(ttlAmt);
		String amtStar = "";
		if (amt.length() < 4) {
			amtStar = "★★★★★★★".substring(0,7-amt.length());
		} else if (amt.length() < 7) {
			amtStar = "★★★★★★★".substring(0,8-amt.length());
		}

		this.graphics.setFont(stdFont);
		this.graphics.setColor(Color.BLACK);
		this.graphics.drawString(amtStar, 842, 670); 
		
		this.graphics.setFont(totalFont.deriveFont(y0p5));
		int len = this.graphics.getFontMetrics().stringWidth(amt);
		int amtStart = 1090 - len;
		this.graphics.drawString(amt, amtStart, 670); 

		this.graphics.setFont(yenFont);
		this.graphics.drawString("Yen", 1090, 670); 
			
	}
	
	public BufferedImage getImage() {
		this.graphics.dispose();
		return this.img;
	}

	protected BufferedImage getResourceImage(String filename) {
		try {
			ClassPathResource resource = new ClassPathResource(IMAGEPATH + filename);
			BufferedImage img = ImageIO.read(resource.getFile());

			int x = img.getWidth();
	        int y = img.getHeight();
	        int white = Color.WHITE.getRGB();
	        BufferedImage imgAlpha = new BufferedImage(x, y, BufferedImage.TYPE_4BYTE_ABGR); 
	        for (int i=0; i < x;i++) {
		        for (int j=0; j < y;j++) {
		        	if (white > img.getRGB(i, j)) {
		        		imgAlpha.setRGB(i, j, img.getRGB(i, j));
		        	}
		        }
	        }
	        
	        return imgAlpha;
		} catch (Throwable e) {
		}
		return null;
	}
	
	private BufferedImage genQRCode(String data) {
	    try {
	        BarcodeFormat format = BarcodeFormat.QR_CODE;
	        int width = 176;
	        int height = 176;

	        Hashtable<EncodeHintType, Object> hints = new Hashtable<>();
	        hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.M);
	        hints.put(EncodeHintType.QR_VERSION, 3);
	        hints.put(EncodeHintType.MARGIN, 0);

	        QRCodeWriter writer = new QRCodeWriter();
	        BitMatrix bitMatrix = writer.encode(data, format, width, height, hints);
	        BufferedImage img =  MatrixToImageWriter.toBufferedImage(bitMatrix);
	        int x = img.getWidth();
	        int y = img.getHeight();
	        int black = Color.BLACK.getRGB();
	        BufferedImage imgAlpha = new BufferedImage(x, y, BufferedImage.TYPE_4BYTE_ABGR); 
	        for (int i=0; i < x;i++) {
		        for (int j=0; j < y;j++) {
		        	if (black == img.getRGB(i, j)) {
		        		imgAlpha.setRGB(i, j, black);
		        	}
		        }
	        }
	        
	        return imgAlpha;
	    } catch (WriterException e) {
	        e.printStackTrace();
	    }
    	return null;
	}
	
	public void setSubTotal(int cnt, int amt, int m) {
		NumberFormat ft = NumberFormat.getNumberInstance();

		this.graphics.setFont(yenFont);
		int end = 1090 + this.graphics.getFontMetrics().stringWidth("Yen");
		
		this.graphics.setFont(yenFont.deriveFont(Font.BOLD));
		int strLen = this.graphics.getFontMetrics().stringWidth("Combinations");
		this.graphics.setFont(totalFont.deriveFont(y0p5));
		strLen += this.graphics.getFontMetrics().stringWidth(ft.format(cnt));
		if (m > 1) {
			this.graphics.setFont(dateFont);
			strLen += this.graphics.getFontMetrics().stringWidth("×");
			this.graphics.setFont(totalFont.deriveFont(y0p5));
			strLen += this.graphics.getFontMetrics().stringWidth(ft.format(m));
		}
		int st = end - strLen;
		
		this.graphics.setColor(Color.BLACK);
		this.graphics.setFont(yenFont.deriveFont(Font.BOLD));
		this.graphics.drawString("Combinations", st, 580); 
		int offset = this.graphics.getFontMetrics().stringWidth("Combinations");

		this.graphics.setFont(totalFont.deriveFont(y0p5));
		this.graphics.drawString(ft.format(cnt), st + offset, 580); 

		if (m > 1) {
			offset += graphics.getFontMetrics().stringWidth(ft.format(cnt));
			this.graphics.setFont(dateFont);
			this.graphics.drawString("×", st + offset, 580+5); 
			offset += graphics.getFontMetrics().stringWidth("×");
			this.graphics.setFont(totalFont.deriveFont(y0p5));
			this.graphics.drawString(ft.format(m), st + offset, 580); 
		}

		String num = ft.format(amt * 100);
		String amtStar;
		if (amt < 10) {
			amtStar = (WAKUREN.equals(this.shikibetsu) ? "★★★★★★":"☆☆☆☆☆☆").substring(0,6-num.length());
		} else  {
			amtStar = (WAKUREN.equals(this.shikibetsu) ? "★★★★★★★":"☆☆☆☆☆☆☆").substring(0,7-num.length());
		}

		this.graphics.setFont(yenFont.deriveFont(Font.BOLD));
		this.graphics.drawString("Each", 805, 620); 
		this.graphics.setFont(stdFont);
		this.graphics.drawString(amtStar, 880, 620); 
		
		this.graphics.setFont(totalFont.deriveFont(y0p5));
		int len = this.graphics.getFontMetrics().stringWidth(num);
		int amtStart = 1090 - len;
		this.graphics.drawString(num,amtStart, 620); 

		this.graphics.setFont(yenFont);
		this.graphics.drawString("Yen", 1090, 620); 
			
	}


}
