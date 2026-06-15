package blockKuzushi.item;

import java.awt.Color;
import java.awt.Graphics;

import blockKuzushi.MainPanel;

public class ItemBallSpeedUp extends Item {
	
	public ItemBallSpeedUp(int x, int y) {
		super(x, y);
		this.color = new Color(155, 155, 0);
		this.name = "ボールスピードアップ";
		this.obtainMessage = "ボールのスピードが上がった...";
		this.scoreMultiplier = 0.01;
	}
	
	public void draw(Graphics g) {
		g.setColor(color);
		g.drawOval(x, y, size, size);
	}
	
	// ボールの向きに合わせてボールの速度を上げる
	public void obtainItem() {
		super.obtainItem();
		MainPanel.increaseBallSpeed(1);
	}
}