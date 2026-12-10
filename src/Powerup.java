import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Powerup {

	private BufferedImage sprite;
	private int x;
	private int y;
	private double scale;
	private String type;

	public Powerup(String type, int x, int y, double scale) {
		// TODO Auto-generated constructor stub
		try {
			if (type.equals("gun")) {
				sprite = ImageIO.read(new File("gunPowerUp.png"));
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("File Not Found!");
			e.printStackTrace();
		}
		this.x = x;
		this.y = y;
		this.scale = scale;
		this.type = type;
	}

	public void draw(Graphics g) {
		g.drawImage(sprite, x, y, getWidth(), getHeight(), null);
	}

	public void move() {
		y += 5;
	}

	public int getWidth() {
		return (int) (sprite.getWidth() * scale);
	}

	public int getHeight() {
		return (int) (sprite.getHeight() * scale);
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public String getType() {
		return type;
	}

}
