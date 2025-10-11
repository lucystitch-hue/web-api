package jp.go.test.testapi.image.part;

import java.awt.Font;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public class DrawingObjects {
	private int widthF = 90;
	private int heightF = 140;
	private int widthH = 60;
	private int heightH = 80;
	private int widthQ = 60;
	private int heightQ = 40;
	private List<DrawingObject> objList = new ArrayList<>();
	private int size;
	public DrawingObjects(int[] stringArray) {
		for (int i=0; i < stringArray.length; i++) {
			DrawingObject obj = new DrawingObject();
			obj.setString(String.valueOf(stringArray[i]));
			objList.add(obj);
		}
		if (this.objList.size() == 1) {
			this.size = 1;
		} else if (this.objList.size() <= 4) {
			this.size = 4;
		} else if (this.objList.size() <= 10) {
			this.size = 10;
		} else {
			this.size = 10;
		}
		while (this.objList.size() < this.size) {
			objList.add(DrawingObject.getStar());
		}
	}
	
	public List<DrawingObject> getList() {
		return this.objList;
	}
	
	public void setGraphics(Graphics2D graphics) {
		objList.forEach(e-> e.setGraphics(graphics));
	}

	public void setFont(Font font) {
		objList.forEach(e-> e.setFont(font));
	}

	public void setBox(int offsetX, int offsetY) {
		if (this.size == 1) {
			objList.forEach(e-> e.setBox(offsetX, offsetY, this.widthF, this.heightF));
			return;
		} 
		int boxWidth;
		int boxHieght;
		int start;
		if (this.size == 4) {
			boxWidth = this.widthH;
			boxHieght = this.heightH;
			start = offsetY + (this.heightF - this.heightH * 2 - 10) / 2;
		} else {
			boxWidth = this.widthQ;
			boxHieght = this.heightQ;
			start = offsetY + (this.heightF - this.heightQ * 5 - 10 * 4) / 2;
		}
		int boxL = offsetX;
		int boxR = offsetX + boxWidth + 10;
		AtomicInteger i = new AtomicInteger();
		AtomicReference<Integer> boxY = new AtomicReference<Integer>(start);
		objList.forEach(e-> {
			if (i.get() % 2 == 0) {
//				if (!e.isStar) {
					e.setBox(boxL, boxY.get(), boxWidth, boxHieght);
//				}
			} else {
//				if (!e.isStar) {
					e.setBox(boxR, boxY.get(), boxWidth, boxHieght);
//				}
				boxY.set(boxY.get() + boxHieght + 10);
			}
			i.getAndIncrement();
		});
		return;
	}

}
