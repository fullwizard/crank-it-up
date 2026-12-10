
public class Cloud extends Obstacle{

	public Cloud(int x, int y) {
		super("cloud.png",  x,  y);
	}

	public Cloud(int x, int y, double scale) {
		super("cloud.png",  x,  y,  scale);
	}

	@Override
	public void move() {
		super.setY(super.getY()+3);

	}

}
