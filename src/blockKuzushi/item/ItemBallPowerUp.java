package blockKuzushi.item;

import java.awt.Color;
import java.awt.Graphics;

import blockKuzushi.Ball;

public class ItemBallPowerUp extends Item {

	public ItemBallPowerUp(int x, int y) {
		super(x, y);
		this.color = Color.MAGENTA;
		this.name = "ボールパワーアップ";
		this.obtainMessage = "ボールの攻撃力が上がった！";
	}
	
	public void draw(Graphics g) {
		g.setColor(color);
		g.drawOval(x, y, size, size);
	}
	
	// ボールの攻撃力を上げる
	public void obtainItem() {
		super.obtainItem();
		Ball.power += 1;
	}
}
