import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class PauseButton {

	private BufferedImage play;
	private BufferedImage pause;
	private int x;
	private int y;
	private double scale = 1;

	public PauseButton(int x, int y, double scale) {
		// TODO Auto-generated constructor stub
		try {
			pause = ImageIO.read(new File("pause.png"));
			play = ImageIO.read(new File("play.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("File Not Found!");
			e.printStackTrace();
		}
		this.x = x;
		this.y = y;
		this.scale = scale;
	}
	public void draw(Graphics g, boolean paused) {
		BufferedImage sprite = pause;
		if (paused) {
			sprite = play;
		}
		g.drawImage(sprite, x, y, getWidth(), getHeight(), null);
	}
	public int getX() {
		return x;
	}
	public void setX(int x2) {
		x =x2;
	}
	public int getY() {
		return y;
	}
	public int getWidth() {
		return (int) (pause.getWidth() * scale);
	}

	public int getHeight() {
		return (int) (pause.getHeight() * scale);
	}

}
