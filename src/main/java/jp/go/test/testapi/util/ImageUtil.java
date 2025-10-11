package jp.go.test.testapi.util;

import java.awt.Color;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.List;
import java.util.Set;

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
import jp.go.test.testapi.image.layout.BakenImage1;
public class ImageUtil {

	public void gen() {
		try {
//			BufferedImage img = new BufferedImage(720, 500, BufferedImage.TYPE_BYTE_BINARY);
//			Graphics2D g = img.createGraphics();
//			g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
//			Font font = new Font("sans-serif",Font.BOLD,20);
//			g.setFont(font);
//			g.setColor(Color.WHITE);
//			g.fillRect(0, 0, 720, 500); //Set background to white
//			g.setColor(Color.BLACK);
//			String nen = "2023";
//			String kai = "1";
//			String day = "4";
//			g.drawString(nen + "year" + kai + "round" + day + "day", 10, 30); //Write text
//			g.drawString("Nakayama", 10, 50); //Write text
////			g.setColor(Color.BLACK);
////			g.fillRect(10, 50, 60, 20); //Set background to white
////			g.setColor(Color.GRAY);
//			g.drawString("5", 20, 70); //Write text
//			g.drawString("Race", 70, 70); //Write text
//			String data ="ABCDEFG123234567890";
//			g.drawImage(genQRCode(data), 10, 120, 160, 160, null);
//			g.drawImage(genQRCode(data), 150, 120, 160, 160, null);
//			g.drawRect(300, 10, 50, 400);
//			Font font1 = new Font("sans-serif",Font.BOLD,30);
//			g.setFont(font1);
//			g.drawString("Win", 310, 50); //Write text
//			g.drawString("Win", 310, 200); //Write text
//			g.dispose();
			
//			BakenImage6 baken = new BakenImage6();
			BakenImage1 baken = new BakenImage1();
//			baken.setBackground();
			baken.setDate("2023", "1", "3");
			baken.setPlace("Nakayama");
			baken.setRace("05");
			baken.setKind("1");
			baken.setRaceName("Make Debut Tokyo");
			baken.setShopName("TEST");
			baken.setDate("1013");
			baken.setKai("57");
			baken.setGrade("GⅡ");
			StringBuilder sb = new StringBuilder();
			sb.append("1060002301040500051338913126060630073874881070000010115000001000001234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678960687");
					
//			sb.append("10600023010409000441843961670606301236040250313000015041300001506130000151316000017131400001000");
//	        sb.append("01234567890123456789012345678901234567890123456789012345678901234567890123456789012345678960600");
	        String dummy = 
	        		"105000220208110004331124793005053023582126113000020000001234567890123456789012345678901234567890123456789012345678901234567890123456789012345660699                                           ";
	        baken.setQrCode(sb.toString());
			List<BetBean> names = new ArrayList<>();
			BetBean a = new BetBean();
			a.setNo_1("7");
			a.setName("Auguri");
			a.setQty("10");
			BetBean b = new BetBean();
			b.setNo_1("15");
			b.setName("Tropical Light");
			b.setQty("100");
			BetBean c = new BetBean();
			c.setNo_1("5");
			c.setName("Maine Coon");
			c.setQty("100");
			BetBean d = new BetBean();
			d.setNo_1("9");
			d.setName("Courageous");
			d.setQty("100");
			BetBean e = new BetBean();
			e.setNo_1("13");
			e.setName("Lei Papale");
			e.setQty("100");
			names.add(a);
			names.add(b);
			names.add(c);
			names.add(d);
			names.add(e);
//			baken.setLine(names);
//	        String[][] names = new String[3][18];
//	        for (int i=0;i<3;i++) {
//		        for (int j=0;j<18;j++) {
//		        	names[i][j] = "0";
//		        }
//	        }
//	        names[0][13] = "1";
//	        names[1][2] = "1";
//	        names[1][4] = "1";
//	        names[1][7] = "1";
//	        names[1][12] = "1";
//	        names[2][2] = "1";
//	        names[2][3] = "1";
//	        names[2][5] = "1";
//	        names[2][4] = "1";
//	        names[2][7] = "1";
//	        names[2][12] = "1";
//	        
//	        baken.setConbination(names);
//	        baken.setAmount(12, 3, 100);
//	        baken.setShubetsu("9","4","1");
	        baken.setTotal(360, 3600);
			ImageIO.write(baken.getImage(), "png", new File("C:\\HORSERACING\\img\\sample1_tansho.png"));
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

	private Image genQRCode(String data) {
	    try {
	        String contents = "http://photo.oscasierra.net";
	        BarcodeFormat format = BarcodeFormat.QR_CODE;
	        int width = 160;
	        int height = 160;

	        Hashtable<EncodeHintType, ErrorCorrectionLevel> hints = new Hashtable<EncodeHintType, ErrorCorrectionLevel>();
	        hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.M);

	        QRCodeWriter writer = new QRCodeWriter();
	        BitMatrix bitMatrix = writer.encode(contents, format, width, height, hints);
	        return MatrixToImageWriter.toBufferedImage(bitMatrix);
	      }
	      catch (WriterException e) {
	        e.printStackTrace();
	      }
    	return null;
		
	}
	
	private void formation() {
		String[] a = {"1","2","3","4"};
		String[] b = {"1","2","3","4"};
		String[] c = {"1","2","3","4","5","7","8"};
		Set<String> kumiawaseSet = new HashSet<>();
		Arrays.asList(a).forEach(ea-> {
			Arrays.asList(b).forEach(eb-> {
				Arrays.asList(c).forEach(ec-> {
					Set<String> set = new HashSet<>();
					set.add(ea);
					set.add(eb);
					set.add(ec);
					if (set.size() == 3) {
						List<String> list = new ArrayList<>();
						list.add(ea);
						list.add(eb);
						list.add(ec);
//						list.sort(Comparator.naturalOrder());
						StringBuffer sb = new StringBuffer();
						list.forEach(e -> {
							sb.append("-");	
								sb.append(e);	
						});
						kumiawaseSet.add(sb.toString().substring(1));
					}
				});
			});
		});
		System.out.println("Number of combinations: " + kumiawaseSet.size());
		kumiawaseSet.forEach(e -> {
			System.out.println(e);
		});
	}
	
	public void convert() throws IOException {
			ClassPathResource resource = new ClassPathResource("static/images/horse_racing_logo.png");
			BufferedImage img = ImageIO.read(resource.getFile());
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
			ImageIO.write(imgAlpha, "png", new File("C:\\HORSERACING\\img\\horse_racing_logo.png"));

	}
	
	public static void main(String[]args) {
		ImageUtil img = new ImageUtil();
		
//		img.formation();
		img.gen();
//		try {
//			img.convert();
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//	String qrcode = "1234567999999999999999999999987600012345";
//	String yohaku = "                                        ";
//	int len = qrcode.length();
//	
//	String result = qrcode.substring(0,len-5) + yohaku;
//	System.out.println(result);
//	result = result.substring(0,65) + qrcode.substring(len-5);
//	System.out.println(result);
	
	
	}
}
