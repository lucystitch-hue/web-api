package jp.go.test.testapi.image.layout;

import java.util.Arrays;

public class BakenImage5 extends BakenImage2 {


	@Override
	public void setBox(int[] no1, int[] no2, int[] no3) {
		this.margin = 200;
        this.imageHight = 180;
        this.lineHight = 160;
        this.fontSize = 73;
        this.StarSize = 75;
        
		int[] a = Arrays.copyOfRange(no1, 0, 5);
		int[] b = Arrays.copyOfRange(no1, 5, 10);
		setBox(a, 0);
		setBox(b, 200);
	}
}
