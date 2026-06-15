package blockKuzushi;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import java.util.EnumMap; // enumをkeyとした場合に最適化された辞書
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList; // 伸縮可能かつ、run()とpaintComponent()での衝突を防止できるリスト

import javax.swing.JPanel;

import blockKuzushi.UI.UIGameOver;
import blockKuzushi.UI.UIHUD;
import blockKuzushi.UI.UIPause;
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

public class MainPanel extends JPanel implements Runnable, MouseMotionListener, KeyListener{
	private static long timeMs = 0; // 現在の生存時間
	private static long lastTimeMs = 0; // 前回ループ時の生存時間
	private static long debuffTimeCount = 0; // 1分(60000ms)が経過するとデバフを強制取得させるタイマー
	
	public static final int WIDTH = 360;
	public static final int HEIGHT = 480;
	
	private static boolean isPaused = true; // 開始時はゲーム説明・操作説明のためにポーズメニューを表示する
	private static boolean isGameOver = false;
	private static boolean isChaosMode = false;
	private static boolean isModeChanged = false; // 長押しでモード切り替えを暴発させないフラグ
	
	// 左右キー入力管理
	private static boolean isRightPressed;
	private static boolean isLeftPressed;
	
	// 隠しコマンド入力管理
	private static boolean isCPressed;
	private static boolean isHPressed;
	private static boolean isAPressed;
	private static boolean isOPressed;
	private static boolean isSPressed;
	
	private static int countTimer = 0; // ゲームの1ループごとに1ずつ増えていくタイマー
	public static int moveCount = 10; // ブロックが動く時のcountTimerの倍数
	private static final int blockColumn = 9; // ブロックの列数
	private static double blockDensity = 0.5; // ブロックの生成密度 
	
	private static double itemRate = 0.5; // ブロック破壊時のアイテム出現率
	private static Map<ItemType, Integer> itemWeight = new EnumMap<>(ItemType.class); // アイテムの種類とその重み
	private static int totalWeight = 0; // アイテムの重みづけ合計値
	private static enum ItemType { // アイテムの種類
		ADD_BALL,
		BALL_POWER_UP,
		BALL_POWER_DOWN,
		BALL_SPEED_UP,
		BALL_SPEED_DOWN,
		BLOCK_DENSITY_UP,
		BLOCK_DENSITY_DOWN,
		BLOCK_SPEED_UP,
		BLOCK_SPEED_DOWN,
		RACKET_SIZE_UP,
		RACKET_SIZE_DOWN;
	}
	
	private UIPause pauseMenu;
	private UIHUD hud;
	private UIGameOver gameOverText = new UIGameOver();
	private Racket racket;
	public Ball ball;
	private static CopyOnWriteArrayList<Block> blockList = new CopyOnWriteArrayList<>(); // 画面上にあるブロックを格納しておくリスト
    private static CopyOnWriteArrayList<Item> itemList = new CopyOnWriteArrayList<>(); // 画面上にあるアイテムを格納しておくリスト
    private static CopyOnWriteArrayList<Ball> ballList = new CopyOnWriteArrayList<>(); // 画面上にあるボールを格納しておくリスト
	
	private Thread gameThread;
	
	public MainPanel() {
		// 画面サイズ指定
		setPreferredSize(new Dimension(WIDTH, HEIGHT));
		addMouseMotionListener(this);
		setFocusable(true);
		addKeyListener(this);
		
		pauseMenu = new UIPause();
		hud = new UIHUD();
		racket = new Racket();
		
		gameStart();
		
		gameThread = new Thread(this);
		gameThread.start();
	}
	
	public static long getTimeMs() {
		return timeMs;
	}
	
	public static boolean getIsChaosMode() {
		return isChaosMode;
	}
	
	// moveCountが変更された時、moveCountが1未満にならないようにしつつ、countTimerもリセットします
	public static void setMoveCount(int value) {
		countTimer = 0;
		moveCount = Math.max(1, value);
	}
	
	public static int getMoveCount() {
		return moveCount;
	}
	
	public static void setBlockDensity(double value) {
		blockDensity = value;
	}
	
	public static double getBlockDensity() {
		return blockDensity;
	}
	
	// ゲーム開始時の初期化を行います
	public static void gameStart() {
		isGameOver = false;
		
		timeMs = 0;
		debuffTimeCount = 0;
		UIHUD.setScore(0);
		
		countTimer = 0;
		setMoveCount(10);
		
		blockList.clear();
		itemList.clear();
		ballList.clear();
		
		Racket.width = 80;
		Racket.setCenterPos(WIDTH / 2);
		ballList.add(new Ball());
		
		// 開始時は1列だけブロックで満たす
		setBlockDensity(1);
		generateBlock(0);
		setBlockDensity(0.5);
		
		// モードによって重みテーブルを切り替え
		if (isChaosMode) {
			itemRate = 1.0;
			itemWeight.put(ItemType.ADD_BALL, 1);
			itemWeight.put(ItemType.BALL_POWER_UP, 1);
			itemWeight.put(ItemType.BALL_POWER_DOWN, 1);
			itemWeight.put(ItemType.BALL_SPEED_UP, 1);
			itemWeight.put(ItemType.BALL_SPEED_DOWN, 1);
			itemWeight.put(ItemType.BLOCK_DENSITY_UP, 1);
			itemWeight.put(ItemType.BLOCK_DENSITY_DOWN, 1);
			itemWeight.put(ItemType.BLOCK_SPEED_UP, 1);
			itemWeight.put(ItemType.BLOCK_SPEED_DOWN, 1);
			itemWeight.put(ItemType.RACKET_SIZE_UP, 1);
			itemWeight.put(ItemType.RACKET_SIZE_DOWN, 1);
		} else {
			itemRate = 0.5;
			itemWeight.put(ItemType.ADD_BALL, 1);
			itemWeight.put(ItemType.BALL_POWER_UP, 1);
			itemWeight.put(ItemType.BALL_POWER_DOWN, 1);
			itemWeight.put(ItemType.BALL_SPEED_UP, 3);
			itemWeight.put(ItemType.BALL_SPEED_DOWN, 3);
			itemWeight.put(ItemType.BLOCK_DENSITY_UP, 1);
			itemWeight.put(ItemType.BLOCK_DENSITY_DOWN, 5);
			itemWeight.put(ItemType.BLOCK_SPEED_UP, 1);
			itemWeight.put(ItemType.BLOCK_SPEED_DOWN, 5);
			itemWeight.put(ItemType.RACKET_SIZE_UP, 2);
			itemWeight.put(ItemType.RACKET_SIZE_DOWN, 2);
		}
		
		totalWeight = 0;
		for (int weight : itemWeight.values()) {
			totalWeight += weight;
		}
	}
	
	public static void addBall() {
		ballList.add(new Ball());
	}
	
	// 1行のブロックを指定したy座標に生成する
	// 密度を指定してランダムにブロックを生成します
	// 密度が1より大きい場合、2以上のhpを持つブロックが生成されることがあります
	public static void generateBlock(int y) {
		int intPart = (int)blockDensity;
		double fractionalPart = blockDensity - intPart;
		
		for (int i = 0; i < blockColumn; i++) {
			int hp = intPart; // 生成されるブロックのhp
			
			// 小数部分を確率として見る
			if (Math.random() < fractionalPart) {
				hp += 1;
			}
			if (hp <= 0) continue;
			
			int x = Block.WIDTH * i;
			blockList.add(new Block(x, y, hp));
		}
	}
	
	// 重みづけに基づいて、ランダムなアイテムを生成します
	private Item generateItem(int x, int y) {
		int random = (int)(Math.random() * totalWeight);
		
		int currentWeight = 0;
		ItemType selectedType = null;
		
		for (ItemType type : itemWeight.keySet()) {
			currentWeight += itemWeight.get(type);
			if (random < currentWeight) {
				selectedType = type;
				break;
			}
		}
		
		switch (selectedType) {
		case ADD_BALL:
			return new ItemAddBall(x, y);
		case BALL_POWER_UP:
			return new ItemBallPowerUp(x, y);
		case BALL_POWER_DOWN:
			return new ItemBallPowerDown(x, y);
		case BALL_SPEED_UP:
			return new ItemBallSpeedUp(x, y);
		case BALL_SPEED_DOWN:
			return new ItemBallSpeedDown(x, y);
		case BLOCK_DENSITY_UP:
			return new ItemBlockDensityUp(x, y);
		case BLOCK_DENSITY_DOWN:
			return new ItemBlockDensityDown(x, y);
		case BLOCK_SPEED_UP:
			return new ItemBlockSpeedUp(x, y);
		case BLOCK_SPEED_DOWN:
			return new ItemBlockSpeedDown(x, y);
		case RACKET_SIZE_UP:
			return new ItemRacketSizeUp(x, y);
		case RACKET_SIZE_DOWN:
			return new ItemRacketSizeDown(x, y);
		default:
			return null;
		}
	}
	
	// 現在画面上に存在する全てのボールの速度を変更します
	public static void increaseBallSpeed(int value) {
		for (Ball ball : ballList) {
			// 正負判別
			int signX = (ball.vx > 0) ? 1 : -1;
			int signY = (ball.vy > 0) ? 1 : -1;
			
			// 速度が1未満になるのを防ぐ
			ball.vx = signX * Math.max(1, Math.abs(ball.vx) + value);
			ball.vy = signY * Math.max(1, Math.abs(ball.vy) + value);
		}
	}
	
	// MouseMotionListener抽象メソッド群
	public void mouseMoved(MouseEvent e) {
		if (isPaused || isGameOver) return;
		int x = e.getX();
		racket.move(x);
		repaint();
	}
	
	public void mouseDragged(MouseEvent e) {
	}
	
	// KeyListener抽象メソッド群
	public void keyReleased(KeyEvent e) {
		// 左右キーによるラケット移動
		if (e.getKeyCode() == KeyEvent.VK_KP_RIGHT || e.getKeyCode() == KeyEvent.VK_RIGHT) {
			isRightPressed = false;
		}
		if (e.getKeyCode() == KeyEvent.VK_KP_LEFT || e.getKeyCode() == KeyEvent.VK_LEFT) {
			isLeftPressed = false;
		}
		
		// Rキーによるゲームのリスタート
		if (e.getKeyCode() == KeyEvent.VK_R) {
			gameStart();
		}
		
		// 隠しコマンド用フラグ
		if (e.getKeyCode() == KeyEvent.VK_C) {
			isCPressed = false;
		}
		if (e.getKeyCode() == KeyEvent.VK_H) {
			isHPressed = false;
		}
		if (e.getKeyCode() == KeyEvent.VK_A) {
			isAPressed = false;
		}
		if (e.getKeyCode() == KeyEvent.VK_O) {
			isOPressed = false;
		}
		if (e.getKeyCode() == KeyEvent.VK_S) {
			isSPressed = false;
		}
		
		if (isGameOver) return;
		
		if (e.getKeyCode() == KeyEvent.VK_SPACE || e.getKeyCode() == KeyEvent.VK_ESCAPE) {
			// スペースキーまたはescキーによるポーズメニューの表示・非表示の切り替え
			isPaused = !isPaused;
		}
	}
	
	public void keyPressed(KeyEvent e) {
		if (e.getKeyCode() == KeyEvent.VK_KP_RIGHT || e.getKeyCode() == KeyEvent.VK_RIGHT) {
			isRightPressed = true;
			System.out.println("RIGHT");
		}
		if (e.getKeyCode() == KeyEvent.VK_KP_LEFT || e.getKeyCode() == KeyEvent.VK_LEFT) {
			isLeftPressed = true;
		}
		
		// 隠しコマンド用フラグ
		if (e.getKeyCode() == KeyEvent.VK_C) {
			isCPressed = true;
		}
		if (e.getKeyCode() == KeyEvent.VK_H) {
			isHPressed = true;
		}
		if (e.getKeyCode() == KeyEvent.VK_A) {
			isAPressed = true;
		}
		if (e.getKeyCode() == KeyEvent.VK_O) {
			isOPressed = true;
		}
		if (e.getKeyCode() == KeyEvent.VK_S) {
			isSPressed = true;
		}
	}
	
	public void keyTyped(KeyEvent e) {
		
	}
	
	
	// ゲームのループ
	public void run() {
		lastTimeMs = System.currentTimeMillis(); // 現在時刻の取得
		
		while(true) {
			long currentTime = System.currentTimeMillis(); // 現在時刻の取得
			long deltaTime = currentTime - lastTimeMs;
			lastTimeMs = currentTime;
			
			// 隠しモード切り替え
			if (isCPressed && isHPressed && isAPressed && isOPressed && isSPressed) {
				if (!isModeChanged) { // 長押しされてもモード切り替えは一度だけ
					isModeChanged = true;
					isChaosMode = !isChaosMode;
					gameStart();
				}
			} else {
				isModeChanged = false;
			}
			
			if (!isPaused) {
				updateBall();
				updateBlock();
				updateItem();
				
				if (countTimer % (moveCount * Block.HEIGHT) == 0) {
					generateBlock(0 - Block.HEIGHT);
				}
				
				countTimer += 1;
				debuffTimeCount += deltaTime;
				if (debuffTimeCount > 60000) {
					debuffTimeCount = 0;
					
					setBlockDensity(getBlockDensity() + 0.5);
					setMoveCount(Math.max(1, getMoveCount() - 1));
					if (!isChaosMode) {
						itemWeight.put(ItemType.BALL_POWER_DOWN, itemWeight.get(ItemType.BALL_POWER_DOWN) + 1);
						itemWeight.put(ItemType.BLOCK_DENSITY_UP, itemWeight.get(ItemType.BLOCK_DENSITY_UP) + 1);
						itemWeight.put(ItemType.BLOCK_SPEED_UP, itemWeight.get(ItemType.BLOCK_SPEED_UP) + 1);
						totalWeight = 0;
						for (int weight : itemWeight.values()) {
							totalWeight += weight;
						}
						
						UIHUD.setObtainMessage("時間経過で難易度がアップした...");
					}
					
				}
				
				// 画面上のボール・アイテムを消して、ゲームが継続しないようにする
				if (isGameOver) {
					itemList.clear();
					ballList.clear(); 
				} else {
					if (isRightPressed) {
						racket.move(Racket.getCenterPos() + 10);
					}
					if (isLeftPressed) {
						racket.move(Racket.getCenterPos() - 10);
					}
					
					isGameOver = ballList.isEmpty(); // 画面上にボールが存在しなくなったらゲームオーバー
					
					timeMs += deltaTime;
				}
			}
			
			repaint();
			
			try {
				Thread.sleep(20);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	
	
	private void updateBall() {
		for (Ball ball : ballList) {
			if (ball.getY() > HEIGHT) {
				ballList.remove(ball);
			}
			
			ball.isIntersected = false;
			
			ball.move();
			// ラケットとボールの衝突
			if (racket.intersects(ball.getX(), ball.getY(), ball.getSize(), ball.getSize())) {
				ball.bounceTop();
			}
		}
	}
	
	private void updateBlock() {
		for (Block block : blockList) {
			// 既に破壊済みか、画面外に出たら削除
			if (!block.isPainted() || block.y > HEIGHT) {
				blockList.remove(block);
			}
			
			if (countTimer % moveCount == 0) {
				block.move();
				if (block.y + Block.HEIGHT >= HEIGHT) { // ブロックが画面の1番下に到達したらゲームオーバー
					isGameOver = true;
				}
			}
			
			// ブロック破壊処理
			for (Ball ball : ballList) {
				if (ball.isIntersected) continue;
				
				if (block.intersects(ball.getX(), ball.getY(), ball.getSize(), ball.getSize())) {
					block.destroy(Ball.power);
					// アイテム生成
					if (Math.random() <= itemRate) {
						Item newItem = generateItem(block.x + Block.WIDTH / 2 - Item.size / 2, block.y + Block.HEIGHT / 2 - Item.size / 2);
						if (newItem != null) itemList.add(newItem);
					}
					
					ball.isIntersected = true;
					
					if (block.intersectsX(ball.getX(), ball.getY(), ball.getSize(), ball.getSize())) {
						ball.bounceX();
					} 
					if (block.intersectsY(ball.getX(), ball.getY(), ball.getSize(), ball.getSize())) {
						ball.bounceY();
					}
				}
			}
		}
	}
	
	private void updateItem() {
		for (Item item : itemList) {
			// 既に入手済みか、画面外に出たら削除
			if (item.isObtained || item.y > MainPanel.HEIGHT) {
				itemList.remove(item);
				continue;
			}
			
			if (racket.intersects(item.x, item.y, Item.size, Item.size)) {
				item.obtainItem();
			}
			
			item.move();
		}
	}
	
	// repaint()が呼ばれた時などに実行される関数
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		// 背景
		g.setColor(Color.BLACK);
		g.fillRect(0,  0,  WIDTH, HEIGHT);
		
		// 隠しモード用表示
		if (isChaosMode) {
			// 文字影
			g.setFont(new Font("SansSerif", Font.BOLD, 20));
			g.setColor(Color.GRAY);
			g.drawString("C", 112, 472);
			g.drawString("H", 127, 472);
			g.drawString("A", 141, 472);
			g.drawString("O", 154, 472);
			g.drawString("S", 170, 472);
			g.drawString("M", 189, 472);
			g.drawString("O", 206, 472);
			g.drawString("D", 221, 472);
			g.drawString("E", 235, 472);
			g.drawString("!", 249, 472);
			
			// 文字虹
			g.setColor(Color.RED);
			g.drawString("C", 110, 470);
			g.setColor(Color.ORANGE);
			g.drawString("H", 125, 470);
			g.setColor(Color.YELLOW);
			g.drawString("A", 139, 470);
			g.setColor(new Color(127, 255, 0));
			g.drawString("O", 152, 470);
			g.setColor(Color.GREEN);
			g.drawString("S", 168, 470);
			g.setColor(Color.CYAN);
			g.drawString("M", 187, 470);
			g.setColor(Color.BLUE);
			g.drawString("O", 204, 470);
			g.setColor(new Color(75, 0, 130));
			g.drawString("D", 219, 470);
			g.setColor(new Color(139, 0, 255));
			g.drawString("E", 233, 470);
			g.setColor(Color.MAGENTA);
			g.drawString("!", 247, 470);
		}
		
		// オブジェクト配置
		racket.draw(g);
		for (Ball ball : ballList) {
			ball.draw(g);
		}
		for (Item i : itemList) {
			i.draw(g);
		}
		for (Block block : blockList) {
			if (block.isPainted()) {
				block.draw(g);
			}
		}
		
		hud.draw(g);
		
		if (isGameOver) {
			gameOverText.draw(g);
		}
		
		if (isPaused) {
			pauseMenu.draw(g);
		}
	}
}
