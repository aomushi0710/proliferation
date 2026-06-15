package blockKuzushi;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

public class Racket {
	
	
	public static int width = 80;
	public static final int HEIGHT = 5;
	
	private static int centerPos;
	
	public Racket() {
		setCenterPos(MainPanel.WIDTH / 2);
	}
	
	public void draw(Graphics g) {
		g.setColor(Color.WHITE);
		g.fillRect(centerPos - width / 2, MainPanel.HEIGHT - HEIGHT, width, HEIGHT);
	}
	
	public void move(int x) {
		if (x < width / 2) {
			centerPos = width / 2;
		} else if (x > MainPanel.WIDTH - width / 2) {
			centerPos = MainPanel.WIDTH - width / 2;
		} else {
			centerPos = x;
		}
	}
	
	public static void setWidth(int value) {
		width = Math.min(Math.max(10, value), MainPanel.WIDTH);
	}
	
	public static int getWidth() {
		return width;
	}
	
	public static void setCenterPos(int value) {
		centerPos = value;
	}
	
	public static int getCenterPos() {
		return centerPos;
	}
	
	// 引数によって作成された矩形と衝突したかどうかを返す
	public boolean intersects(int x, int y, int width, int height) {
		Rectangle thisRect = new Rectangle(centerPos - Racket.width / 2, MainPanel.HEIGHT - HEIGHT, Racket.width, HEIGHT);
		Rectangle targetRect = new Rectangle(x, y, width, height);
		return thisRect.intersects(targetRect);
	}
}
