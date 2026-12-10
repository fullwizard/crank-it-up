import java.awt.Graphics;

public class Meteor extends Obstacle {

	private int angle;

	public Meteor(int x, int y) {
		// TODO Auto-generated constructor stub
		super("meteor.png", x, y);
		if (Math.random() * 2 < 1) {
			angle = (int) (Math.random() * -45) + 270;
		} else {
			angle = (int) (Math.random() * 45) + 270;
		}

	}

	public Meteor(int x, int y, double scale) {
		// TODO Auto-generated constructor stub
		super("meteor.png", x, y, scale);
		if (Math.random() * 2 < 1) {
			angle = (int) (Math.random() * -45) + 270;
		} else {
			angle = (int) (Math.random() * 45) + 270;
		}
	}

	@Override
	public void draw(Graphics g) {
		super.draw(g, angle);
	}

	@Override
	public void move() {
		int xMove = (int) (Math.cos(Math.toRadians(angle)) * 4);
		int yMove = (int) (Math.sin(Math.toRadians(angle)) * 4);
		super.setX(super.getX() - xMove);
		super.setY(super.getY() - yMove);

	}

}
