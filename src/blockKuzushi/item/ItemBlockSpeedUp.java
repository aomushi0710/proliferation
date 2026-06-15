package blockKuzushi.item;

import java.awt.Color;
import java.awt.Graphics;

import blockKuzushi.MainPanel;

public class ItemBlockSpeedUp extends Item {

	public ItemBlockSpeedUp(int x, int y) {
		super(x, y);
		this.color = new Color(155, 0, 0);
		this.name = "ブロックスピードアップ";
		this.obtainMessage = "ブロックのスピードが上がった...";
		this.scoreMultiplier = 0.01;
	}
	
	public void draw(Graphics g) {
		g.setColor(color);
		g.drawOval(x, y, size, size);
	}
	
	// ブロックの移動速度を上げる
	public void obtainItem() {
		super.obtainItem();
		if (MainPanel.moveCount > 1) {
			MainPanel.setMoveCount(MainPanel.getMoveCount() - 1);
		} else {
			this.obtainMessage = "ブロックのスピードは既に最速だ";
		}
	}
}
