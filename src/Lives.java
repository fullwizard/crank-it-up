import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Lives {
	private static BufferedImage fullHeart;
	private static BufferedImage emptyHeart;
	private int numLives;
	private BufferedImage[] liveSprites;
	public Lives(int numLives) {
		this.numLives = numLives;
		liveSprites = new BufferedImage[numLives];
		try {
			fullHeart = ImageIO.read(new File("FullHeart.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("File Not Found!");
			e.printStackTrace();
		}
		try {
			emptyHeart = ImageIO.read(new File("EmptyHeart.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("File Not Found!");
			e.printStackTrace();
		}
		for (int i = 0; i < liveSprites.length; i++) {
			liveSprites[i] = fullHeart;
		}
	}

	public void draw(Graphics g) {
		for (int i = 0; i < liveSprites.length; i++) {
			g.drawImage(liveSprites[i], 15 + i *30, 15, 32, 32, null);
		}
	}

	/**
	 * @return the numLives
	 */
	public int getNumLives() {
		return numLives;
	}

	/**
	 * @param numLives the numLives to set
	 */
	public void setNumLives(int numLives) {
		this.numLives = numLives;
		for (int i = 0; i < liveSprites.length; i++) {
			if (i > numLives-1) {
				liveSprites[i] = emptyHeart;
			}
		}
	}


}
