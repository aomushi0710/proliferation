package blockKuzushi.item;

import java.awt.Color;
import java.awt.Graphics;

import blockKuzushi.MainPanel;

public class ItemBlockDensityDown extends Item {

	public ItemBlockDensityDown(int x, int y) {
		super(x, y);
		this.color = Color.CYAN;
		this.name = "ブロック密度ダウン";
		this.obtainMessage = "ブロックの密度が下がった！";
	}
	
	public void draw(Graphics g) {
		g.setColor(color);
		g.drawOval(x, y, size, size);
	}
	
	// ブロックの生成密度を下げる
	public void obtainItem() {
		super.obtainItem();
		if (MainPanel.getBlockDensity() > 0.1) {
			MainPanel.setBlockDensity(MainPanel.getBlockDensity() - 0.1);
		} else {
			this.obtainMessage = "ブロックの密度は既に最低だ";
		}
	}
}
