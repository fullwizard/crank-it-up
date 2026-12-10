import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class SettingsListener implements ActionListener, ChangeListener {

	private GamePanel gamePanel;
	private SettingsWindow settingsWindow;

	public SettingsListener(GamePanel panel, SettingsWindow window) {
		gamePanel = panel;
		settingsWindow = window;

		settingsWindow.getOkButton().addActionListener(this);
		settingsWindow.getResetButton().addActionListener(this);
		settingsWindow.getUFOMovement().addActionListener(this);
		settingsWindow.getSpawnSlider().addChangeListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e) {

		boolean noIssues = true;
		Object source = e.getSource();
		if (source == settingsWindow.getUFOMovement()) {
			settingsWindow.changeTemp();
			settingsWindow.getUFOMovement().setText("Will switch UFO movement after OK");
		}

		if (source == settingsWindow.getOkButton()) {
			if (settingsWindow.getTemp()) {
				gamePanel.switchUFOMovementPattern();
			}
			int spawnDifficulty = settingsWindow.getSpawnSlider().getValue();
			try {
				int lives = Integer.parseInt(settingsWindow.getLivesField().getText());
				if (lives < 1) {
					throw new NumberFormatException();
				}
				gamePanel.setStartingLives(lives);
			} catch (NumberFormatException e2) {
				settingsWindow.getLivesField().setText("Must enter a positive integer");
				settingsWindow.getLivesField().selectAll();
				noIssues = false;
			}
			try {
				int altitude = Integer.parseInt(settingsWindow.getAltitudeField().getText());
				if (altitude < 0) {
					throw new NumberFormatException();
				}
				gamePanel.setStartingAltitude(altitude);
			} catch (NumberFormatException e2) {
				settingsWindow.getAltitudeField().setText("Must enter a positive integer");
				settingsWindow.getAltitudeField().selectAll();
				noIssues = false;
			}

			gamePanel.setSpawnModifier((6 - spawnDifficulty) * 300);

			if (noIssues) {
				settingsWindow.dispose();
				gamePanel.resetGame();
//				gamePanel.getT().start();
			}

		} else if (source == settingsWindow.getResetButton()) {
			settingsWindow.reset();
		}
	}

	@Override
	public void stateChanged(ChangeEvent e) {

		if (e.getSource() == settingsWindow.getSpawnSlider()) {
			int value = settingsWindow.getSpawnSlider().getValue();
//			System.out.println("Spawn Rate Multiplier: " + value);
		}
	}
}