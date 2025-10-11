package jp.go.test.testapi.image.part;

import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import jp.go.test.testapi.bean.baken.BetBean;

public class Lines {
	protected static final String TANSHO = "1";
	protected static final String FUKUSHO = "2";
	protected static final String GANBARE = "G";
	protected static final String UMATAN = "6";
	protected static final String URAARI = "U";

	private List<Line> lineList = new ArrayList<>();
	private int tansho;
	private int fukusho;

	private String getShikibetsu(BetBean bet) {
		if (bet.getShikibetsu().equals(UMATAN)) {
			if ("01".equals(bet.getNo_3())) {
				return URAARI;
			}
		}
		return bet.getShikibetsu();
	}
	
	public Lines(List<BetBean> bets, String shikibetsu, int times) {
		if (GANBARE.equals(shikibetsu)) {
			Line line = Line.getInstance(1, GANBARE);
			line.setNo(Integer.valueOf(bets.get(0).getNo_1()));
			line.setName(bets.get(0).getName());
			line.setAmt(bets.get(0).getAmt());
			lineList.add(line);
			this.tansho = bets.get(0).getAmt();
			this.fukusho = bets.get(1).getAmt();
		} else {
			bets.stream().forEach(e-> {
				Line line = Line.getInstance(times, getShikibetsu(e));
				line.setNo(Integer.valueOf(e.getNo_1()), Integer.valueOf(e.getNo_2()),Integer.valueOf(e.getNo_3()));
				if (TANSHO.equals(shikibetsu) || FUKUSHO.equals(shikibetsu)) {
					line.setName(e.getName());
				}
				line.setAmt(e.getAmt());
				lineList.add(line);
			});

			if (!(TANSHO.equals(shikibetsu) || FUKUSHO.equals(shikibetsu) || GANBARE.equals(shikibetsu))) {
				if (bets.size() == 1) {
					Line line = Line.getInstance(times,shikibetsu);
					line.setStar();
					lineList.add(line);
					lineList.add(line);
				}
			} 
			
			if (bets.size() == 2 || bets.size() == 6 || bets.size() == 9) {
				Line line = Line.getInstance(times,shikibetsu);
				line.setStar();
				lineList.add(line);
			}
		}
	}
	;
	public List<BufferedImage> getLineImageList() {
		return lineList.stream().map(Line::getImage).collect(Collectors.toList());
	}
	public int getTansho() {
		return tansho;
	}
	public void setTansho(int tansho) {
		this.tansho = tansho;
	}
	public int getFukusho() {
		return fukusho;
	}
	public void setFukusho(int fukusho) {
		this.fukusho = fukusho;
	}
}
