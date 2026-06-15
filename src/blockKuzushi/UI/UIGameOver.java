package blockKuzushi.UI;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

public class UIGameOver {
	
	public void draw(Graphics g) {
		g.setColor(Color.CYAN);
		g.drawString("Aキー・Cキー・Hキー・Oキー・Sキーを同時に押すと...？", 20, 30);
		
		g.setColor(Color.DARK_GRAY);
		g.drawString("Rキーを押して再スタート", 111, 301);
		
		g.setColor(Color.WHITE);
		g.drawString("Rキーを押して再スタート", 110, 300);
		
		g.setFont(new Font("SansSerif", Font.PLAIN, 20));
		g.setColor(Color.DARK_GRAY);
		g.drawString("[ 生き延びた時間:", 72, 222);
		g.drawString(String.format("%s ]", UIHUD.getTimeText()), 232, 222);
		
		g.setColor(Color.WHITE);
		g.drawString("[ 生き延びた時間:", 70, 220);
		g.drawString(String.format("%s ]", UIHUD.getTimeText()), 230, 220);
		
		g.setColor(Color.DARK_GRAY);
		g.drawString("[ SCORE:", 72, 252);
		g.drawString(String.format("%010d ]", UIHUD.getScore()), 172, 252);
		
		g.setColor(Color.YELLOW);
		g.drawString("[ SCORE:", 70, 250);
		g.drawString(String.format("%010d ]", UIHUD.getScore()), 170, 250);
		
		g.setFont(new Font("SansSerif", Font.BOLD, 50));
		g.setColor(Color.DARK_GRAY);
		g.drawString("GAME OVER", 30, 155);
		
		g.setColor(Color.RED);
		g.drawString("GAME OVER", 25, 150);
		
		
	}
}
