package blockKuzushi.item;

import java.awt.Color;
import java.awt.Graphics;

import blockKuzushi.MainPanel;

public class ItemBlockSpeedDown extends Item {

	public ItemBlockSpeedDown(int x, int y) {
		super(x, y);
		this.color = Color.RED;
		this.name = "ブロックスピードダウン";
		this.obtainMessage = "ブロックのスピードが下がった！";
	}
	
	public void draw(Graphics g) {
		g.setColor(color);
		g.drawOval(x, y, size, size);
	}
	
	// ブロックの移動速度を下げる
	public void obtainItem() {
		super.obtainItem();
		if (MainPanel.moveCount < 10) {
			MainPanel.setMoveCount(MainPanel.getMoveCount() + 1);
		} else {
			this.obtainMessage = "ブロックのスピードは既に最遅だ";
		}
	}
}
