package blockKuzushi.UI;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

import blockKuzushi.MainPanel;
import blockKuzushi.item.Item;
import blockKuzushi.item.ItemAddBall;
import blockKuzushi.item.ItemBallPowerDown;
import blockKuzushi.item.ItemBallPowerUp;
import blockKuzushi.item.ItemBallSpeedDown;
import blockKuzushi.item.ItemBallSpeedUp;
import blockKuzushi.item.ItemBlockDensityDown;
import blockKuzushi.item.ItemBlockDensityUp;
import blockKuzushi.item.ItemBlockSpeedDown;
import blockKuzushi.item.ItemBlockSpeedUp;
import blockKuzushi.item.ItemRacketSizeDown;
import blockKuzushi.item.ItemRacketSizeUp;

public class UIPause {
	
	private static final int OFFSET = 20;
	private static final int HEIGHT = MainPanel.HEIGHT - OFFSET * 2;
	private static final int WIDTH = MainPanel.WIDTH - OFFSET * 2;
	
	private static final ItemAddBall itemAddBall = new ItemAddBall(40, 155);
	private static final ItemBallPowerUp itemBallPowerUp = new ItemBallPowerUp(40, 170);
	private static final ItemBallPowerDown itemBallPowerDown = new ItemBallPowerDown(40, 185);
	private static final ItemBallSpeedUp itemBallSpeedUp = new ItemBallSpeedUp(40, 200);
	private static final ItemBallSpeedDown itemBallSpeedDown = new ItemBallSpeedDown(40, 215);
	private static final ItemBlockDensityUp itemBlockDensityUp = new ItemBlockDensityUp(40, 230);
	private static final ItemBlockDensityDown itemBlockDensityDown = new ItemBlockDensityDown(40, 245);
	private static final ItemBlockSpeedUp itemBlockSpeedUp = new ItemBlockSpeedUp(40, 260);
	private static final ItemBlockSpeedDown itemBlockSpeedDown = new ItemBlockSpeedDown(40, 275);
	private static final ItemRacketSizeUp itemRacketSizeUp = new ItemRacketSizeUp(40, 290);
	private static final ItemRacketSizeDown itemRacketSizeDown = new ItemRacketSizeDown(40, 305);
	private static final Item[] itemList = { // 全種類のアイテムの実体を格納した配列
		itemAddBall,
		itemBallPowerUp,
		itemBallPowerDown,
		itemBallSpeedUp,
		itemBallSpeedDown,
		itemBlockDensityUp,
		itemBlockDensityDown,
		itemBlockSpeedUp,
		itemBlockSpeedDown,
		itemRacketSizeUp,
		itemRacketSizeDown,
	};
	
	public void draw(Graphics g) {
		g.drawRect(OFFSET, OFFSET, WIDTH, HEIGHT);
		g.setColor(Color.BLACK);
		g.fillRect(OFFSET, OFFSET, WIDTH, HEIGHT);
		
		g.setFont(new Font("SansSerif", Font.PLAIN, 12));
		g.setColor(Color.RED);
		g.drawString("PAUSE", 160, 50);
		
		g.setColor(Color.WHITE);
		g.drawString("・操作説明", 40, 70);
		g.drawString("ラケットを動かす: 左右キー・マウスカーソル", 40, 85);
		g.drawString("再スタート: Rキー", 40, 100);
		g.drawString("ポーズメニューを開く・閉じる: スペースキー・escキー", 40, 115);
		if (MainPanel.getIsChaosMode()) {
			g.drawString("CHAOS MODE 切り替え: A・C・H・O・Sキー同時押し", 40, 130);
		} else {
			g.drawString("？？？？？？？？？？？: ？？？？？？？？？？？？？", 40, 130);
		}
		
		g.drawString("・アイテム", 40, 150);
		for (int i = 0; i<itemList.length; i++) {
			itemList[i].draw(g);
			g.setColor(Color.WHITE);
			g.drawString(itemList[i].name, 55, 165 + i * 15);
		}
		
		if (MainPanel.getIsChaosMode()) {
			g.drawString("・CHAOS MODEの遊び方", 40, 335);
			g.setColor(Color.YELLOW);
			g.drawString("ブロックを壊すと必ずアイテムが出現！", 40, 350);
			g.setColor(Color.GREEN);
			g.drawString("各アイテムの出現確率は全て統一！", 40, 365);
			g.setColor(Color.CYAN);
			g.drawString("時間経過によるデメリットなし！", 40, 380);
		} else {
			g.drawString("・遊び方", 40, 335);
			g.setColor(Color.YELLOW);
			g.drawString("迫りくるブロックを壊し続けて生き残れ！", 40, 350);
			g.setColor(Color.WHITE);
			g.drawString("ブロックを壊すとたまにアイテムが現れる。", 40, 365);
			g.drawString("有利なアイテムだけを狙ってラケットでキャッチ！", 40, 380);
			g.drawString("1分経過するごとに、ブロックは勢いを増す！", 40, 395);
		}
	}
}
