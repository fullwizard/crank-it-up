import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public abstract class Obstacle {
	private BufferedImage sprite;
	private int x;
	private int y;
	private double scale = 1.3;

	public Obstacle(String fileName, int x, int y) {
		// TODO Auto-generated constructor stub
		try {
			sprite = ImageIO.read(new File(fileName));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("File Not Found!");
			e.printStackTrace();
		}
		this.x = x;
		this.y = y;
		this.scale = 1;
	}

	public Obstacle(String fileName, int x, int y, double scale) {
		// TODO Auto-generated constructor stub
		try {
			sprite = ImageIO.read(new File(fileName));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("File Not Found!");
			e.printStackTrace();
		}
		this.x = x;
		this.y = y;
		this.scale = scale;
	}

	public void draw(Graphics g) {
		g.drawImage(sprite, x, y, getWidth(), getHeight(), null);
	}

	public void draw(Graphics g, double scale) {
		g.drawImage(sprite, x, y, getWidth(), getHeight(), null);
	}

	public void draw(Graphics g, int angle) {
		Graphics2D g2 = (Graphics2D) g;
		AffineTransform oldTransform = g2.getTransform();
		g2.rotate(Math.toRadians(angle + 45), x + sprite.getWidth() / 2.0, y + sprite.getHeight() / 2.0);
		g2.drawImage(sprite, x, y, getWidth(), getHeight(), null);
		g2.setTransform(oldTransform);
	}

	public abstract void move();

	/**
	 * @return the x
	 */
	public int getX() {
		return x;
	}

	/**
	 * @param x the x to set
	 */
	public void setX(int x) {
		this.x = x;
	}

	/**
	 * @return the y
	 */
	public int getY() {
		return y;
	}

	/**
	 * @param y the y to set
	 */
	public void setY(int y) {
		this.y = y;
	}

	/**
	 * @return the y
	 */

	public int getWidth() {
		return (int) (sprite.getWidth() * scale);
	}

	public int getHeight() {
		return (int) (sprite.getHeight() * scale);
	}
}
