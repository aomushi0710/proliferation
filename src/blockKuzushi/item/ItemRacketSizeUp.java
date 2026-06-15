package blockKuzushi.item;

import java.awt.Color;
import java.awt.Graphics;

import blockKuzushi.MainPanel;
import blockKuzushi.Racket;

public class ItemRacketSizeUp extends Item {
	
	public ItemRacketSizeUp(int x, int y) {
		super(x, y);
		this.color = Color.WHITE;
		this.name = "ラケットサイズアップ";
		this.obtainMessage = "ラケットが広くなった！";
	}
	
	public void draw(Graphics g) {
		g.setColor(color);
		g.drawOval(x, y, size, size);
	}
	
	// ラケットの横幅を大きくする
	public void obtainItem() {
		super.obtainItem();
		if (Racket.getWidth() < MainPanel.WIDTH) {
			Racket.setWidth(Racket.getWidth() + 10);
		} else {
			this.obtainMessage = "ラケットのサイズは既に最大だ";
		}
	}
}
