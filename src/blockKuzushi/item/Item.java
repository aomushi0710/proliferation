package blockKuzushi.item;

import java.awt.Color;
import java.awt.Graphics;

import blockKuzushi.UI.UIHUD;

public class Item {
	
	public String name; // アイテム名
	public Color color; // アイテム色
	public boolean isObtained; // 既に入手済みであるかどうか
	public String obtainMessage; // 入手時に表示されるメッセージ
	
	public static int score = 100;
	public double scoreMultiplier = 0.0;
	
	public static final int size = 10;
	public static final int vy = 1; // 落下速度
	public int x, y; // 現在位置

	public Item(int x, int y) {
		isObtained = false;
		this.x = x;
		this.y = y;
	}
	
	public void move() {
		this.y += vy;
	}
	
	// アイテムの描画
	public void draw(Graphics g) {
	}
	
	// アイテムを入手した時の処理
	public void obtainItem() {
		UIHUD.addScore(score);
		UIHUD.addScoreMultiplier(scoreMultiplier);
		UIHUD.setObtainMessage(obtainMessage);
		isObtained = true;
	}
}