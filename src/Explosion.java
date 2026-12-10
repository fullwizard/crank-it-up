import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Explosion {
	private BufferedImage sprite;
	private int x;
	private int y;
	private double scale = 1.3;
	private boolean destroyed = false;
	public Explosion(int x, int y, double scale) {
		// TODO Auto-generated constructor stub
		// TODO Auto-generated constructor stub
		try {
			sprite = ImageIO.read(new File("explosion.png"));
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
		if (!destroyed) {
			g.drawImage(sprite, x, y, getWidth(), getHeight(), null);
		}

	}
	public int getWidth() {
		return (int) (sprite.getWidth() * scale);
	}

	public int getHeight() {
		return (int) (sprite.getHeight() * scale);
	}
	public void destroy() {
		destroyed = true;
	}
}
