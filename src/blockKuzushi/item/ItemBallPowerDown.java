package blockKuzushi.item;

import java.awt.Color;
import java.awt.Graphics;

import blockKuzushi.Ball;

public class ItemBallPowerDown extends Item {
	
	public ItemBallPowerDown(int x, int y) {
		super(x, y);
		this.color = new Color(155, 0, 155);
		this.name = "ボールパワーダウン";
		this.obtainMessage = "ボールの攻撃力が下がった...";
		this.scoreMultiplier = 0.01;
	}
	
	public void draw(Graphics g) {
		g.setColor(color);
		g.drawOval(x, y, size, size);
	}
	
	// ボールの攻撃力を下げる
		public void obtainItem() {
			super.obtainItem();
			if (Ball.power > 1) {
				Ball.power -= 1;
			} else {
				this.obtainMessage = "ボールの攻撃力は既に最低だ";
			}
		}
}
