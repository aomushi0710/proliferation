package blockKuzushi;

import java.awt.Color;
import java.awt.Graphics;

import blockKuzushi.UI.UIHUD;

public class Ball {
	
	public static final int SIZE = 8;
	
	private int x, y;
	public int vx, vy; // 移動速度
	
	// 移動速度の初期設定
	public static final int INITIALVX = 5;
	public static final int INITIALVY = -5;
	
	public static int power = 1; // 1回の衝突でブロックに与えられるダメージ
	
	public boolean isIntersected = false;
	
	public Ball() {
		x = Racket.getCenterPos() - SIZE / 2; // ラケットの中央
		y = MainPanel.HEIGHT - Racket.HEIGHT - SIZE; // ラケットの上面
		
		if (Math.random() <= 0.5) {
			vx = INITIALVX;
		} else {
			vx = -INITIALVX;
		}
		
		vy = INITIALVY;
	}
	
	public void draw(Graphics g) {
		g.setColor(Color.YELLOW);
		g.fillOval(x, y, SIZE, SIZE);
	}
	
	public void move() {
		x += vx;
		y += vy;
		
		if (x < 0) {
			x = 0;
			bounceRight();
		}
		if (x > MainPanel.WIDTH - SIZE) {
			x = MainPanel.WIDTH - SIZE;
			bounceLeft();
		}
		
		if (y < UIHUD.HEIGHT) {
			y = UIHUD.HEIGHT;
			bounceBottom();
		}
	}
	
	// 右に反射
	public void bounceRight() {
		vx = Math.abs(vx);
	}
	
	// 左に反射
	public void bounceLeft() {
		vx = -Math.abs(vx);
	}
	
	// 下に反射
		public void bounceBottom() {
		vy = Math.abs(vy);
		}
	
	// 上に反射
	public void bounceTop() {
		vy = -Math.abs(vy);
	}
	
	// 左右反転
	public void bounceX() {
		vx *= -1;
	}
	
	// 上下反転
	public void bounceY() {
		vy *= -1;
	}
	
	public int getX() {
		return x;
	}
	
	public int getY() {
		return y;
	}
	
	public int getSize() {
		return SIZE;
	}
}
