import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class GameListener implements MouseListener, MouseMotionListener, KeyListener, ActionListener {

	private GamePanel gamePanel;
	int originalSpeed;

	public GameListener(GamePanel panel) {
		gamePanel = panel; // save reference to the panel we are listening on
		gamePanel.addMouseListener(this); // register listener with panel
		gamePanel.addMouseMotionListener(this);
		gamePanel.addKeyListener(this);
		originalSpeed = gamePanel.getPlayer().getSpeed();
	}

	// mouseClicked (press/release in same spot) means I want to create a new
	// rectangle
	// mousePressed (press and hold) means I'm going to possibly start dragging a
	// rectangle
	@Override
	public void mouseClicked(MouseEvent e) {
//		int width = 30;
//		int height = 20;
//
//		Color color;
//		if (e.isControlDown()) {
//			color = Color.BLUE;
//		}
//		else {
//			color = Color.RED;
//		}
//		// modify state to include a new rectangle
////		rectPanel.addRectangle(new Rectangle(e.getX(), e.getY(), width, height, new Color( (int) (Math.random() * 256), (int) (Math.random() * 256), (int) (Math.random() * 256))));
//		// repaint so user can see this new state
//		gamePanel.repaint();
	}

	@Override
	public void mouseEntered(MouseEvent e) {
	}

	@Override
	public void mouseExited(MouseEvent e) {
	}

	@Override
	public void mousePressed(MouseEvent e) {
		PauseButton o = gamePanel.getPauseButton();
		int x = e.getX();
		int y = e.getY();
		boolean inButton = (x > o.getX() && x < o.getX() + o.getWidth())
				&& (y > o.getY() && y < o.getY() + o.getHeight());
		if (inButton) {
			gamePanel.flipPause();
		}
	}

	@Override
	public void mouseReleased(MouseEvent e) {
	}

	@Override
	public void mouseDragged(MouseEvent e) {
//		// TODO Auto-generated method stub
//		if (currentlyDraggingRectangle != null) {
//			currentlyDraggingRectangle.setX(e.getX() - offsetX);
//			currentlyDraggingRectangle.setY(e.getY() - offsetY);
//		}
//		rectPanel.repaint();
	}

	@Override
	public void mouseMoved(MouseEvent e) {
		// TODO Auto-generated method stub

	}

	public GameListener() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub

	}

	@Override

	// use this one
	public void keyPressed(KeyEvent e) {
		// TODO Auto-generated method stub
		Player player = gamePanel.getPlayer();
		if (e.getKeyCode() == KeyEvent.VK_A) {
			player.setTurningLeft(true);
		}
		if (e.getKeyCode() == KeyEvent.VK_D) {
			player.setTurningRight(true);
		}
		if (e.getKeyCode() == KeyEvent.VK_W) {
			player.setSpeed(originalSpeed + 2);
		}
		gamePanel.repaint();
	}

	@Override
	public void keyReleased(KeyEvent e) {
		Player player = gamePanel.getPlayer();
		if (e.getKeyCode() == KeyEvent.VK_W) {
			player.setSpeed(originalSpeed);
		}
		if (e.getKeyCode() == KeyEvent.VK_A) {
			player.setTurningLeft(false);
		}
		if (e.getKeyCode() == KeyEvent.VK_D) {
			player.setTurningRight(false);
		}
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object source = e.getSource();

		if (source == gamePanel.getT() && !gamePanel.getPaused()) {
			gamePanel.updateFrame();
		}
		if (source == gamePanel.getE()) {
			gamePanel.destroyExplosion();
			if (gamePanel.hasExplosions()) {
				gamePanel.getE().start();
			}
		}
		if (source == gamePanel.getShotCooldown() && gamePanel.getPlayer().getShooting()) {
			gamePanel.getBullets().add(gamePanel.getPlayer().shoot());
		}
		if (source == gamePanel.getReset()) {
			gamePanel.resetGame();
		}
		if (source == gamePanel.getSettings()) {
			gamePanel.openSettings();
		}
		if (source == gamePanel.getAbout()) {
			gamePanel.openAbout(); // make sure to add high score
		}
	}

}
