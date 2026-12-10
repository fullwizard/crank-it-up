import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Bullet {

	private int angle;
	private BufferedImage sprite;
	private int x;
	private int y;
	private double scale;

	public Bullet(int x, int y, int angle) {
		// TODO Auto-generated constructor stub

		try {
			sprite = ImageIO.read(new File("bullet.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("File Not Found!");
			e.printStackTrace();
		}
		this.x = x;
		this.y = y;
		this.scale = 0.7;
		this.angle = angle;
	}

	public void draw(Graphics g) {
		Graphics2D g2 = (Graphics2D) g;
		AffineTransform oldTransform = g2.getTransform();
		g2.rotate(Math.toRadians(angle - 90), x + sprite.getWidth() / 2.0, y + sprite.getHeight() / 2.0);
		g2.drawImage(sprite, x, y, getWidth(), getHeight(), null);
		g2.setTransform(oldTransform);
	}

	public boolean collided(Obstacle o) {
		return ((x > o.getX() && x < o.getX() + o.getWidth())
				|| (x + getWidth() > o.getX() && x + getWidth() < o.getX() + o.getWidth()))
				&& ((y > o.getY() && y < o.getY() + o.getHeight())
						|| (y + getHeight() > o.getY() && y + getHeight() < o.getY() + o.getHeight()));

	}

	public void move() {
		int xMove = (int) (Math.cos(Math.toRadians(angle)) * 6);
		int yMove = (int) (Math.sin(Math.toRadians(angle)) * 6);
		x = x - xMove;
		y = (y - yMove);

	}

	public int getWidth() {
		return (int) (sprite.getWidth() * scale);
	}

	public int getHeight() {
		return (int) (sprite.getHeight() * scale);
	}

}
