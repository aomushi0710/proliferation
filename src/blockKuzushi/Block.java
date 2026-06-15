package blockKuzushi;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.geom.Line2D;

import blockKuzushi.UI.UIHUD;

public class Block {
	
	
	public static final int WIDTH = 40;
	public static final int HEIGHT = 16;
	
	public int x, y;
	
	private int score;
	public int hp; // ブロックの耐久力
	
	private boolean isPainted;
	
	public Block(int x, int y, int hp) {
		this.x = x;
		this.y = y;
		this.score = hp * 10;
		this.hp = hp;
		isPainted = true;
	}
	
	public void draw(Graphics g) {
		g.setColor(calculateBlockColor(hp));
		g.fillRect(x, y, WIDTH, HEIGHT);
		g.setColor(Color.WHITE);
		g.drawRect(x, y, WIDTH, HEIGHT);
		g.setColor(Color.BLACK);
		g.drawRect(x+2, y+2, WIDTH-4, HEIGHT-4);
	}
	
	// hpの値に基づいて、ブロックの色を生成します
	private Color calculateBlockColor(int hp) {
		int colorValue = Math.max(0, 255 - 51 * (hp - 1));
		return new Color(0, colorValue, colorValue);
	}
	
	public void destroy(int value) {
		hp -= value;
		if (hp <= 0) {
			isPainted = false;
			UIHUD.addScore(score);
		}
	}
	
	public boolean isPainted() {
		return isPainted;
	}
	
	// 引数によって作成された矩形と衝突したかどうかを返す
	public boolean intersects(int x, int y, int width, int height) {
		Rectangle thisRect = new Rectangle(this.x, this.y, WIDTH, HEIGHT);
		Rectangle targetRect = new Rectangle(x, y, width, height);
		return thisRect.intersects(targetRect);
	}
	
	// 引数によって作成される矩形の左辺と右辺に衝突したかどうかを返す
	public boolean intersectsX(int x, int y, int width, int height) {
		Line2D lineRight = new Line2D.Float(this.x + WIDTH, this.y, this.x + WIDTH, this.y + HEIGHT);
		Line2D lineLeft = new Line2D.Float(this.x, this.y + HEIGHT, this.x, this.y);
		Rectangle targetRect = new Rectangle(x, y, width, height);
		return lineRight.intersects(targetRect) || lineLeft.intersects(targetRect);
	}
	
	// 引数によって作成される矩形の上辺と下辺に衝突したかどうかを返す
		public boolean intersectsY(int x, int y, int width, int height) {
			Line2D lineTop = new Line2D.Float(this.x, this.y, this.x + WIDTH, this.y);
			Line2D lineBottom = new Line2D.Float(this.x + WIDTH, this.y + HEIGHT, this.x, this.y + HEIGHT);
			Rectangle targetRect = new Rectangle(x, y, width, height);
			return lineTop.intersects(targetRect) || lineBottom.intersects(targetRect);
		}
	
	public void move() {
		this.y += 1;
	}
}
