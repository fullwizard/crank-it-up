import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Player {

	private BufferedImage sprite;
	private int x;
	private int y;
	private int angle;
	private int speed;
	private boolean turningLeft;
	private boolean turningRight;
	private Lives lives;
	private boolean shooting;
	private int uses = 0;

	public Player(String fileName, int speed) {
		try {
			sprite = ImageIO.read(new File(fileName));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("File Not Found!");
			e.printStackTrace();
		}
		this.x = 0;
		this.y = 0;
		this.speed = speed;
		this.angle = 90;
		lives = new Lives(3);
		shooting = false;
	}

	public Player(String fileName, int x, int y, int speed, int lives) {
		try {
			sprite = ImageIO.read(new File(fileName));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("File Not Found!");
			e.printStackTrace();
		}
		this.x = x;
		this.y = y;
		this.speed = speed;
		this.angle = 90;
		this.lives = new Lives(lives);
	}

	public void draw(Graphics g) {
		Graphics2D g2 = (Graphics2D) g;
		AffineTransform oldTransform = g2.getTransform();
		g2.rotate(Math.toRadians(angle - 90), x + sprite.getWidth() / 2.0, y + sprite.getHeight() / 2.0);
		g2.drawImage(sprite, x, y, null);
		g2.setTransform(oldTransform);
	}

	public boolean collided(Obstacle o) {
		return ((x > o.getX() && x < o.getX() + o.getWidth())
				|| (x + sprite.getWidth() > o.getX() && x < o.getX() + o.getWidth()))
				&& (y > o.getY() && y < o.getY() + o.getHeight()
						|| (y + sprite.getHeight() > o.getY() && y < o.getY() + o.getHeight()));
	}

	public boolean collided(Powerup o) {
		boolean collided = ((x > o.getX() && x < o.getX() + o.getWidth())
				|| (x + sprite.getWidth() > o.getX() && x < o.getX() + o.getWidth()))
				&& (y > o.getY() && y < o.getY() + o.getHeight()
						|| (y + sprite.getHeight() > o.getY() && y < o.getY() + o.getHeight()));
		if (collided) {
			if (o.getType().equals("gun")) {
				shooting = true;
				uses = 0;
			}
		}
		return collided;
	}

	public void move() {
//		System.out.println(angle);
		if (turningLeft) {
			angle -= 9;
		}
		if (turningRight) {
			angle += 9;
		}
		x -= (int) (Math.cos(Math.toRadians(angle)) * speed);
		y -= (int) (Math.sin(Math.toRadians(angle)) * speed);
	}

	public Bullet shoot() {
		uses++;
		if (uses > 30) {
			shooting = false;
		}
		int bulletX = x + (int) (Math.cos(Math.toRadians(angle - 90)) * 8);
		int bulletY = y + (int) (Math.sin(Math.toRadians(angle - 90)) * -10);
		return new Bullet(bulletX, bulletY, angle);
	}
//	private int calcMovementVectorX() {
//		return
//	}
//
//	private int calcMovementVectorY() {
//		return
//	}

	/**
	 * @param sprite the sprite to set
	 */
	public void setSprite(BufferedImage sprite) {
		this.sprite = sprite;
	}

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

	public void setAngle(int angle) {
		this.angle = angle;
	}

	public int getAngle() {
		return angle;
	}

	public int getSpeed() {
		// TODO Auto-generated method stub
		return speed;
	}

	public void setSpeed(int i) {
		speed = i;
		// TODO Auto-generated method stub

	}

	public Lives getLives() {
		return lives;
		// TODO Auto-generated method stub

	}

	public void setLives(int i) {
		lives.setNumLives(i);
		// TODO Auto-generated method stub

	}

	public void setTurningLeft(boolean t) {
		turningLeft = t;
	}

	public void setTurningRight(boolean t) {
		turningRight = t;
	}

	public boolean getShooting() {
		return shooting;
	}

}
