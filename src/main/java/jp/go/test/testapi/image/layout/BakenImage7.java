package jp.go.test.testapi.image.layout;

import java.util.Arrays;
public class BakenImage7 extends BakenImage2 {

	@Override
	public void setBox(int[] no1, int[] no2, int[] no3) {
		this.margin = 180;
        this.imageHight = 75;
        this.lineHight = 75;
        this.fontSize = 35;
        this.StarSize = 45;
        
		int[] a = Arrays.copyOfRange(no1, 0, 5);
		int[] b = Arrays.copyOfRange(no1, 5, 10);
		int[] c = Arrays.copyOfRange(no1, 10, 15);
		int[] d = Arrays.copyOfRange(no1, 15, 18);
		setBox(a, 0);
		setBox(b, 85);
		setBox(c, 170);
		setBox(d, 255);
	}
}
