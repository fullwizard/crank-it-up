import java.awt.Color;
//import java.awt.Container;
import java.awt.Font;
import java.awt.Graphics;
import java.io.File;
import java.util.ArrayList;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.WindowConstants;

public class GamePanel extends JPanel {
	// starting vals

//	private int DIFFICULTY_INCREASE = 500; //difficulty increase every _ ft
	private static final int TRANSITION_ALTITUDE = 5000;
	private static final int SPACE_ALTITUDE = 7000;
	private static final int ALIENS_ALTITUDE = 2 * (SPACE_ALTITUDE - TRANSITION_ALTITUDE) + SPACE_ALTITUDE;

	private int altitude;
	private Player player;
	private JFrame window;
	private ArrayList<Obstacle> obstacles = new ArrayList<>();
	private ArrayList<Explosion> explosions = new ArrayList<>();
	private Timer t;
	private Timer e;
	private Timer shotCooldown;
	private int DIFFICULTY_INCREASE = 900;
	private int STARTING_ALTITUDE = 100;
	private int NUM_LIVES = 5;
	private boolean paused = false;
	JMenuBar bar;
	JMenu options;
	JMenuItem about;
	JMenuItem settings;
	JMenuItem reset;
	GameListener listener;
	PauseButton pause;
	JLabel gameOver;

	ArrayList<Clip> clips = new ArrayList<>();
	ArrayList<Powerup> powerups = new ArrayList<>();
	ArrayList<Bullet> bullets = new ArrayList<>();

	public GamePanel() {
		altitude = STARTING_ALTITUDE;
		window = new JFrame("Crank it UP(wards)!");
		window.setSize(300, 400);
		setLayout(null);
		player = new Player("rocket.png", window.getWidth() / 2 - 20, window.getHeight() - 70, 4, NUM_LIVES);
		window.setLocation(100, 200);
		window.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		bar = new JMenuBar();
		options = new JMenu("Options");
		about = new JMenuItem("About");
		settings = new JMenuItem("Settings");
		reset = new JMenuItem("Reset");
		bar.add(options);
		options.add(about);
		options.add(settings);
		bar.add(reset);
		window.setJMenuBar(bar);
		listener = new GameListener(this);

		gameOver = new JLabel("Game Over!");
		gameOver.setBounds(28, window.getHeight() / 2 - 70, window.getWidth(), 30);
		try {
			Font PressStart2P = Font.createFont(Font.TRUETYPE_FONT, new File("PressStart2P-Regular.ttf"));
			PressStart2P = PressStart2P.deriveFont(25f);
			gameOver.setFont(PressStart2P);
		} catch (Exception e) {
			e.printStackTrace();
		}
		gameOver.setForeground(new Color(150, 50, 41));
		this.add(gameOver);
		gameOver.setVisible(false);

		window.setContentPane(this);
		window.setVisible(true);
		setFocusable(true);
		requestFocusInWindow();
		t = new Timer(20, listener);
		e = new Timer(300, listener);
		shotCooldown = new Timer(500, listener);
		about.addActionListener(listener);
		settings.addActionListener(listener);
		reset.addActionListener(listener);
		pause = new PauseButton(window.getWidth() - 60, 15, 1.0);

	}

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Color skyColor;
		if (altitude < TRANSITION_ALTITUDE) {
			skyColor = new Color(115, 216, 230);
		} else if (altitude > SPACE_ALTITUDE) {
			skyColor = new Color(31, 33, 33);
		} else {

			double temp = (altitude - TRANSITION_ALTITUDE) / (0.0 + SPACE_ALTITUDE - TRANSITION_ALTITUDE);
			int red = (int) (115 + (31 - 115) * temp);
			int green = (int) (216 + (33 - 216) * temp);
			int blue = (int) (230 + (33 - 230) * temp);

			skyColor = new Color(red, green, blue);
		}

		g.setColor(skyColor);
		g.fillRect(0, 0, getWidth(), getHeight());
		player.draw(g);
		for (Obstacle o : obstacles) {
			o.draw(g);
		}
		for (Explosion o : explosions) {
			o.draw(g);
		}
		for (Powerup o : powerups) {
			o.draw(g);
		}
		for (Bullet o : bullets) {
			o.draw(g);
		}
		player.getLives().draw(g);
		g.setColor(Color.WHITE);
		g.setFont(new Font("Arial", Font.BOLD, 10));

		g.drawString("Altitude: " + altitude + " ft", 20, 55);
		pause.setX(window.getWidth() - 60);
		pause.draw(g, paused);

	}

	public void playGame() {
		t.start();
		playMusic("RollerdiscoRumble.wav", true);
		gameOver.setVisible(false);

	}

	public void resetGame() {
		System.out.println("You reached " + altitude + " ft!");
//		window.getWidth() / 2 - 20, window.getHeight() - 70
		player = new Player("rocket.png", window.getWidth() / 2 - 20, window.getHeight() - 70, player.getSpeed(),
				NUM_LIVES);
		obstacles = new ArrayList<>();
		explosions = new ArrayList<>();
		altitude = STARTING_ALTITUDE;
//		repaint();
		for (Clip clip : clips) {
			clip.stop();
		}
		clips = new ArrayList<>();
		powerups = new ArrayList<>();
		playGame();
	}

	public void boundaries() {
		if (player.getX() < -25) {
			player.setX(window.getWidth() - 10);
		}
		if (player.getY() < 0) {
			player.setY(0);
		}
		if (player.getX() > window.getWidth() - 10) {
			player.setX(-25);
		}
		if (player.getY() > window.getHeight() - 90) {
			player.setY(window.getHeight() - 90);
		}

	}

	/**
	 * @return the player
	 */
	public void playMusic(String fileName, boolean looping) {
		try {
			File soundFile = new File(fileName); // Open an audio input stream from a wave File
			AudioInputStream audioIn = AudioSystem.getAudioInputStream(soundFile);
			Clip clip = AudioSystem.getClip(); // Get a sound clip resource.
			clip.open(audioIn); // Open audió clip and load samples from the audio input stream.
			clip.start();
			if (looping) {
				clip.loop(Clip.LOOP_CONTINUOUSLY);
			}
			clips.add(clip);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void updateFrame() {
		altitude += 2 * (4.0 / player.getSpeed() + 0.5);

		int spawnRate = Math.max(10, 40 - altitude / DIFFICULTY_INCREASE);
		int powerUpSpawn = (int) (Math.random() * 1000);
		int rInt = (int) (Math.random() * spawnRate);
		if (rInt == 0) {
			int rX = (int) (Math.random() * (window.getWidth() - 48));
			if (altitude < SPACE_ALTITUDE) {
				obstacles.add(new Cloud(rX, -10, 1.5));
			} else if (altitude < ALIENS_ALTITUDE) {
				obstacles.add(new Meteor(rX, -10, 1));
			} else {
				int rInt4 = (int) (Math.random() * 4);
				if (rInt4 < 3) {
					obstacles.add(new Meteor(rX, -10, 1));
				} else {
					obstacles.add(new UFO(rX, -10, 1.7, 3, this, 70));
				}
			}
		}
		if (powerUpSpawn == 666) {
			int rX = (int) (Math.random() * (window.getWidth() - 48));
			powerups.add(new Powerup("gun", rX, -10, 1.2));
		}

		for (int i = obstacles.size() - 1; i >= 0; i--) {
			Obstacle obstacle = obstacles.get(i);
			if (player.collided(obstacle)) {
				player.setLives(player.getLives().getNumLives() - 1);
				explosions.add(new Explosion(obstacle.getX(), obstacle.getY(), 1.5));
				e.start();
				obstacles.remove(i);
				playMusic("boom.wav", false);

			}
		}
		for (Obstacle o : obstacles) {
			o.move();
		}
		for (int i = bullets.size() - 1; i >= 0; i--) {
			bullets.get(i).move();
			for (int j = obstacles.size() - 1; j >= 0; j--) {
				if (bullets.get(i).collided(obstacles.get(j))) {
					explosions.add(new Explosion(obstacles.get(j).getX(), obstacles.get(j).getY(), 1.5));
					e.start();
					obstacles.remove(j);
					bullets.remove(i);
					playMusic("boom.wav", false);
					break;
				}
			}

		}
		for (int i = powerups.size() - 1; i >= 0; i--) {
			powerups.get(i).move();
			if (player.collided(powerups.get(i))) {
				shotCooldown.start();
				powerups.remove(i);
			}
		}
		player.move();
		boundaries();
		repaint();

		t.stop();
		t.start();

		if (player.getLives().getNumLives() < 1) {
			System.out.println("You reached " + altitude + " ft!");
			t.stop();
			for (Clip clip : clips) {
				clip.stop();
			}
			playMusic("boom.wav", false);
			clips = new ArrayList<>();
			gameOver.setVisible(true);
		}

	}

	public void openSettings() {
		SettingsWindow settingsWindow = new SettingsWindow(this, player.getLives().getNumLives(), STARTING_ALTITUDE);
		t.stop();
	}

	public void openAbout() {

		paused = true;
		JFrame aboutWindow = new JFrame("About");

		aboutWindow.setSize(300, 400);
		aboutWindow.setLocation(window.getX() + window.getWidth() - 10, window.getY());
		aboutWindow.setLayout(null);
		aboutWindow.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);

		JLabel titleLabel = new JLabel("Crank it UP(wards)!");
		titleLabel.setBounds(30, 15, aboutWindow.getWidth(), 30);
		try {
			Font fasterOne = Font.createFont(Font.TRUETYPE_FONT, new File("FasterOne-Regular.ttf"));
			fasterOne = fasterOne.deriveFont(18f);
			titleLabel.setFont(fasterOne);
		} catch (Exception e) {
			e.printStackTrace();
		}

		JLabel creatorLabel = new JLabel("Created by Lior Balan");
		creatorLabel.setBounds(aboutWindow.getWidth() / 2 - 65, 60, aboutWindow.getWidth(), 25);

		JLabel controlsLabel = new JLabel("Controls: ");
		controlsLabel.setBounds(aboutWindow.getWidth() / 2 - 35, 100, aboutWindow.getWidth(), 25);

		JLabel wLabel = new JLabel("W - Speed Boost");
		wLabel.setBounds(aboutWindow.getWidth() / 2 - 60, 130, aboutWindow.getWidth(), 25);

		JLabel aLabel = new JLabel("A - Turn Left");
		aLabel.setBounds(aboutWindow.getWidth() / 2 - 50, 160, aboutWindow.getWidth(), 25);

		JLabel dLabel = new JLabel("D - Turn Right");
		dLabel.setBounds(aboutWindow.getWidth() / 2 - 50, 190, aboutWindow.getWidth(), 25);

		JLabel instruction = new JLabel("Instructions:");
		instruction.setBounds(aboutWindow.getWidth() / 2 - 40, 220, aboutWindow.getWidth(), 25);

		JLabel instruction1 = new JLabel("Try to get as high up as possible!");
		instruction1.setBounds(aboutWindow.getWidth() / 2 - 100, 250, aboutWindow.getWidth(), 25);

		JLabel instruction2 = new JLabel("Don't hit any obstacles!");
		instruction2.setBounds(aboutWindow.getWidth() / 2 - 70, 280, aboutWindow.getWidth(), 25);

		JLabel instruction3 = new JLabel("Make sure to interact with bullet powerups!");
		instruction3.setBounds(20, 310, aboutWindow.getWidth(), 25);

		JLabel musicCredit = new JLabel("Music Credit: Vince Chang");
		musicCredit.setBounds(aboutWindow.getWidth() / 2 - 80, 340, aboutWindow.getWidth(), 25);

		aboutWindow.add(titleLabel);
		aboutWindow.add(creatorLabel);
		aboutWindow.add(controlsLabel);
		aboutWindow.add(wLabel);
		aboutWindow.add(aLabel);
		aboutWindow.add(dLabel);
		aboutWindow.add(instruction);
		aboutWindow.add(instruction1);
		aboutWindow.add(instruction2);
		aboutWindow.add(musicCredit);
		aboutWindow.add(instruction3);
		aboutWindow.setVisible(true);
	}

	/**
	 * @return the sTARTING_ALTITUDE
	 */
	public int getSTARTING_ALTITUDE() {
		return STARTING_ALTITUDE;
	}

	/**
	 * @param sTARTING_ALTITUDE the sTARTING_ALTITUDE to set
	 */
	public void setStartingAltitude(int sTARTING_ALTITUDE) {
		STARTING_ALTITUDE = sTARTING_ALTITUDE;
	}

	/**
	 * @return the nUM_LIVES
	 */
	public int getNUM_LIVES() {
		return NUM_LIVES;
	}

	/**
	 * @param nUM_LIVES the nUM_LIVES to set
	 */
	public void setStartingLives(int nUM_LIVES) {
		NUM_LIVES = nUM_LIVES;
	}

	public Player getPlayer() {
		return player;
	}

	public void destroyExplosion() {
		// TODO Auto-generated method stub
		explosions.remove(0);
		e.stop();
	}

	public void flipPause() {
		paused = !paused;
		if (paused) {
			for (Clip clip : clips) {
				clip.stop();
			}
			repaint();
		} else {
			for (Clip clip : clips) {
				clip.start();
			}
		}
	}

	public boolean getPaused() {
		return paused;
	}

	public Timer getT() {
		return t;
	}

	public Timer getE() {
		return e;
	}

	/**
	 * @return the bar
	 */
	public JMenuBar getBar() {
		return bar;
	}

	/**
	 * @return the options
	 */
	public JMenu getOptions() {
		return options;
	}

	/**
	 * @return the about
	 */
	public JMenuItem getAbout() {
		return about;
	}

	/**
	 * @return the settings
	 */
	public JMenuItem getSettings() {
		return settings;
	}

	/**
	 * @return the reset
	 */
	public JMenuItem getReset() {
		return reset;
	}

	public void setAltitude(int altitude2) {
		altitude = altitude2;

	}

	public int getSpawnDifficulty() {
		return DIFFICULTY_INCREASE;

	}

	public PauseButton getPauseButton() {
		return pause;

	}

	public Timer getShotCooldown() {
		return shotCooldown;
	}

	public void setSpawnModifier(int spawnDifficulty) {
		// TODO Auto-generated method stub
		this.DIFFICULTY_INCREASE = spawnDifficulty;
	}

	public boolean hasExplosions() {
		return explosions.size() > 0;
	}

	public void switchUFOMovementPattern() {
		// TODO Auto-generated method stub
		UFO.switchUFOMovementPattern();
	}

	public ArrayList<Bullet> getBullets() {
		// TODO Auto-generated method stub
		return bullets;
	}

}
