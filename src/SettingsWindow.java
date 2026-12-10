import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JSlider;
import javax.swing.JTextField;

public class SettingsWindow extends JFrame {

	private static int defaultLives = 3;
	private static int defaultAltitude = 100;

	private JSlider spawnSlider;
	private JTextField livesField;
	private JTextField altitudeField;
	private JButton okButton;
	private JButton resetButton;
	private JButton UFOMovement;
	private GamePanel panel;
	private boolean temp = false;

	public SettingsWindow(GamePanel panel, int lives, int altitude) {
		this.panel = panel;

		setTitle("Settings");
		setSize(350, 300);
		setLayout(null);
		setLocationRelativeTo(null);

		JLabel spawnLabel = new JLabel("Obstacle Spawning");
		spawnLabel.setFont(new Font("Arial", Font.BOLD, 14));
		spawnLabel.setBounds(20, 10, 200, 25);

		spawnSlider = new JSlider(1, 5, 3);
		spawnSlider.setBounds(20, 40, 250, 40);
		spawnSlider.setMajorTickSpacing(2);
		spawnSlider.setPaintTicks(true);
		spawnSlider.setPaintLabels(true);

		JLabel livesLabel = new JLabel("Lives:");
		livesLabel.setBounds(20, 95, 100, 25);
		livesField = new JTextField("" + lives);
		livesField.setBounds(90, 95, 167, 25);

		JLabel altitudeLabel = new JLabel("Starting Altitude:");
		altitudeLabel.setBounds(20, 135, 120, 25);
		altitudeField = new JTextField("" + altitude);
		altitudeField.setBounds(145, 135, 167, 25);
		JLabel ftLabel = new JLabel("ft");
		ftLabel.setBounds(230, 135, 200, 25);
		if (UFO.getUFOMovementPattern()) {
			UFOMovement = new JButton("Switch to UFO movement pattern #2");
		} else {
			UFOMovement = new JButton("Switch to UFO movement pattern #1");
		}
//		UFOMovement = new JButton("Switch to UFO movement pattern #2");
		UFOMovement.setBounds(30, 180, 280, 30);
		okButton = new JButton("OK");
		okButton.setBounds(70, 220, 80, 30);
		resetButton = new JButton("Reset");
		resetButton.setBounds(180, 220, 80, 30);

		SettingsListener listener = new SettingsListener(panel, this);

		add(spawnLabel);
		add(spawnSlider);
		add(livesLabel);
		add(livesField);
		add(altitudeLabel);
		add(altitudeField);
		add(ftLabel);
		add(UFOMovement);
		add(okButton);
		add(resetButton);

		setVisible(true);

		defaultLives = lives;
		defaultAltitude = altitude;
	}

	public void reset() {
		livesField.setText("" + defaultLives);
		altitudeField.setText("" + defaultAltitude);
	}

	/**
	 * @return the spawnSlider
	 */
	public JSlider getSpawnSlider() {
		return spawnSlider;
	}

	/**
	 * @return the livesField
	 */
	public JTextField getLivesField() {
		return livesField;
	}

	/**
	 * @return the altitudeField
	 */
	public JTextField getAltitudeField() {
		return altitudeField;
	}

	/**
	 * @return the okButton
	 */
	public JButton getOkButton() {
		return okButton;
	}

	/**
	 * @return the resetButton
	 */
	public JButton getResetButton() {
		return resetButton;
	}

	/**
	 * @return the uFOMovement
	 */
	public JButton getUFOMovement() {
		return UFOMovement;
	}

//	public void changeUFOMovementText() {
//		// TODO Auto-generated method stub
////		UFOMovement.setText("Switch to UFO movement pattern #2");
//		panel.switchUFOMovementPattern();
//		temp = false;
//	}

	public void changeTemp() {
		temp = !temp;
	}

	public boolean getTemp() {
		return temp;
	}

}