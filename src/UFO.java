
public class UFO extends Obstacle {

	int speed;
	int yInc;
	GamePanel window;
	static boolean pattern1 = true;

	public UFO(int x, int y, double scale, int speed, GamePanel window, int yInc) {
		super("UFO.png", x, y, scale);
		this.speed = speed;
		this.window = window;
		this.yInc = yInc;
	}

	@Override
	public void move() {
		if (pattern1) {
			if (getX() < -25) {
				setX(window.getWidth() - 10);
//				speed *= -1;
				setY(getY() + yInc);
			}
			if (getX() > window.getWidth() - 10) {
				setX(-25);
//				speed *= -1;
				setY(getY() + yInc);
			}
			setX(getX() + speed);
			return;
		}
		if (getX() < 0) {
			setX(0);
			speed *= -1;
			setY(getY() + yInc);
		}
		if (getX() > window.getWidth() - 60) {
			setX(window.getWidth() - 60);
			speed *= -1;
			setY(getY() + yInc);
		}
		setX(getX() + speed);
	}

	public static void switchUFOMovementPattern() {
		// TODO Auto-generated method stub
		pattern1 = !pattern1;
	}

	public static boolean getUFOMovementPattern() {
		return pattern1;
	}

}
