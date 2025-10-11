package jp.go.test.testapi.image.part;

public class FormationW extends Formation{
	
	public FormationW(int x, int y) {
		super(x, y);
	}

	@Override
	public void setValues(int[] values) {
		int k = 0;
		for (int i = 0; i < boxes.length; i++) {
			for (int j = 0; j < boxes[i].length; j++) {
				if (k < values.length) {
					boxes[i][j].setString(String.valueOf(values[k]));
				} else {
					if (k >= 18) {
						boxes[i][j].setNon();
					} else {
						boxes[i][j].setFillStar();
						boxes[i][j].setFont(this.starFont);
					}
				}
				k++;
			}
		}
	}

	@Override
	public void drowImage() {
		for (int i = 0; i < boxes.length; i++) {
			for (int j = 0; j < boxes[i].length; j++) {
				boxes[i][j].Fill();
			}
		}
	}
}
