package blockKuzushi.item;

import java.awt.Color;
import java.awt.Graphics;

import blockKuzushi.MainPanel;

public class ItemBlockDensityUp extends Item {
	
	public ItemBlockDensityUp(int x, int y) {
		super(x, y);
		this.color = new Color(0, 155, 155);
		this.name = "ブロック密度アップ";
		this.obtainMessage = "ブロックの密度が上がった...";
		this.scoreMultiplier = 0.01;
	}
	
	public void draw(Graphics g) {
		g.setColor(color);
		g.drawOval(x, y, size, size);
	}
	
	// ブロックの生成密度を上げる
	public void obtainItem() {
		super.obtainItem();
		MainPanel.setBlockDensity(MainPanel.getBlockDensity() + 0.1);
	}
}
