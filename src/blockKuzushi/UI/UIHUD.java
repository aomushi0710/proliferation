package blockKuzushi.UI;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

import blockKuzushi.MainPanel;

public class UIHUD {
	
	public static final int WIDTH = 360, HEIGHT = 16;
	
	private static int score = 0;
	private static double scoreMultiplier = 1.0;
	private static String timeText; // テキスト化された生存時間
	
	public static int messageTimer; // obtainMessageの表示時間管理用タイマー
	public static String obtainMessage = ""; // アイテム取得メッセージ
	
	public void draw(Graphics g) {
		// UI表示スペース
		g.setColor(Color.BLACK);
		g.fillRect(0, 0, WIDTH, HEIGHT);
		g.setFont(new Font("SansSerif", Font.PLAIN, 12));
		
		// score表示
		g.setColor(Color.WHITE);
		g.drawString("SCORE: " + score, 10, 12);
		
		// 生存時間表示
		long totalSecond = MainPanel.getTimeMs() / 1000;
		long minute = totalSecond / 60;
		long second = totalSecond % 60;
		timeText = String.format("%02d:%02d", minute, second);
		g.drawString(String.format("TIME: %s", timeText),  290, 12);
		
		// obtainMessage表示
		g.drawString(obtainMessage, 90, 12);
		
		// アイテム取得メッセージは自動で削除
		if (messageTimer > 0) {
			messageTimer--;
		} else {
			obtainMessage = "";
		}
	}
	
	public static void setScore(int value) {
		score = value;
	}
	
	public static int getScore() {
		return score;
	}
	
	public static void addScore(int value) {
		score += value * scoreMultiplier;
	}
	
	public static void setScoreMultiplier(double value) {
		scoreMultiplier = value;
	}
	
	public static void addScoreMultiplier(double value) {
		scoreMultiplier += value;
	}
	
	public static String getTimeText() {
		return timeText;
	}
	
	// アイテム取得メッセージの表示時間も初期化する
	static public void setObtainMessage(String s) {
		obtainMessage = s;
		messageTimer = 100;
	}
}
