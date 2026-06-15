package blockKuzushi.item;

import java.awt.Color;
import java.awt.Graphics;

import blockKuzushi.Racket;

public class ItemRacketSizeDown extends Item {
	
	public ItemRacketSizeDown(int x, int y) {
		super(x, y);
		this.color = Color.GRAY;
		this.name = "ラケットサイズダウン";
		this.obtainMessage = "ラケットが狭くなった...";
		this.scoreMultiplier = 0.01;
	}
	
	public void draw(Graphics g) {
		g.setColor(color);
		g.drawOval(x, y, size, size);
	}
	
	// ラケットの横幅を小さくする
	public void obtainItem() {
		super.obtainItem();
		if (Racket.getWidth() > 10) {
			Racket.setWidth(Racket.getWidth() - 10);
		} else {
			this.obtainMessage = "ラケットのサイズは既に最小だ";
		}
	}
}
