package blockKuzushi.item;

import java.awt.Color;
import java.awt.Graphics;

import blockKuzushi.MainPanel;

public class ItemBallSpeedDown extends Item {
	
	public ItemBallSpeedDown(int x, int y) {
		super(x, y);
		this.color = new Color(255, 255, 155);
		this.name = "ボールスピードダウン";
		this.obtainMessage = "ボールのスピードが下がった！";
	}
	
	public void draw(Graphics g) {
		g.setColor(color);
		g.drawOval(x, y, size, size);
	}
	
	// ボールの向きに合わせてボールの速度を下げる
	public void obtainItem() {
		super.obtainItem();
		MainPanel.increaseBallSpeed(-1);
	}
}
