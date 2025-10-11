package jp.go.test.testapi.bean;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;

public class BetBean {
	String shikibetsu;
	String no_1;
	String no_2;
	String name;
	String qty;
	public String getShikibetsu() {
		return shikibetsu;
	}
	public void setShikibetsu(String shikibetsu) {
		this.shikibetsu = shikibetsu;
	}
	public String getNo_1() {
		return no_1;
	}
	public void setNo_1(String no_1) {
		this.no_1 = no_1;
	}
	public String getNo_2() {
		return no_2;
	}
	public void setNo_2(String no_2) {
		this.no_2 = no_2;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getQty() {
		return qty;
	}
	public void setQty(String qty) {
		this.qty = qty;
	}
	public int getAmt() {
		return Integer.valueOf(qty) * 100;
	}
	public int getQtyint() {
		return Integer.valueOf(qty);
	}
	public String getAmtStr() {
		NumberFormat ft = NumberFormat.getNumberInstance();
		return ft.format(getAmt());
	}
	
	public static List<BetBean> getList(String qrCode, int format) {
		List<BetBean> returnList = new ArrayList<>();
		if (format == 1) {
			for (int i = 0; i < 10; i++) {
				String bet = qrCode.substring(i*10, i*10+10);
				if ("0".equals(bet.substring(0,1))) {
					break;
				}
				
				BetBean bean = new BetBean();
				bean.setShikibetsu(bet.substring(0,1));
				bean.setNo_1(bet.substring(1,3));
				bean.setNo_2(bet.substring(3,5));
				bean.setQty(bet.substring(5));
				returnList.add(bean);
			}
		}
		
		return returnList;
	}
}
