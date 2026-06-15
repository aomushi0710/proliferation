package blockKuzushi.item;

import java.awt.Color;
import java.awt.Graphics;

import blockKuzushi.MainPanel;

public class ItemAddBall extends Item {

	public ItemAddBall(int x, int y) {
		super(x, y);
		this.color = Color.YELLOW;
		this.name = "ボール追加";
		this.obtainMessage = "ボールが増えた！";
	}
	
	public void draw(Graphics g) {
		g.setColor(color);
		g.drawOval(x, y, size, size);
	}
	
	// ボールのインスタンスを追加する
	public void obtainItem() {
		super.obtainItem();
		MainPanel.addBall();
	}
}
