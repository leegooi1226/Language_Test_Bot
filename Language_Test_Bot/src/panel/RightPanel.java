package panel;
import javax.swing.*;
import javax.swing.border.Border;

import java.awt.*;

public class RightPanel extends JPanel {
	public RightPanel() {
		//set a panel	
			setLayout(new BorderLayout());
			setBackground(new Color(176, 176, 184));
			setPreferredSize(new Dimension(250, 700));
		//set a border line
	        Border line = BorderFactory.createMatteBorder(0, 0, 1, 0, Color.black);
	        Border padding = BorderFactory.createEmptyBorder(10, 10, 10, 10);
		//JPanel
			JPanel scorePanel = new JPanel();
			scorePanel.setLayout(new BorderLayout());
			add(scorePanel, BorderLayout.NORTH);
			scorePanel.setPreferredSize(new Dimension(250, 100));
			
			JPanel optionPanel = new JPanel();
			optionPanel.setLayout(new BorderLayout());
			add(optionPanel, BorderLayout.CENTER);
		//Button
			JButton startButton= new JButton("開始");
			add(startButton, BorderLayout.SOUTH);
			startButton.setPreferredSize(new Dimension(250, 200));
			startButton.setFont(new Font("DFKai-SB", Font.BOLD, 30));


		//score bar
			JLabel scoreLabel= new JLabel("答對題數",SwingConstants.CENTER);
			scoreLabel.setFont(new Font("DFKai-SB", Font.BOLD, 50));

			scorePanel.add(scoreLabel, BorderLayout.NORTH);
		
			JLabel CountscoreLabel= new JLabel("0",SwingConstants.CENTER);
			CountscoreLabel.setFont(new Font("DFKai-SB", Font.BOLD, 30));
			scorePanel.add(CountscoreLabel, BorderLayout.CENTER);
			
			CountscoreLabel.setBorder(BorderFactory.createCompoundBorder(line, padding));
		//option bar
			JPanel directionPanel = new JPanel();
			optionPanel.add(directionPanel, BorderLayout.NORTH);
			JLabel directiontTitle=new JLabel("出題顯示語言",SwingConstants.LEFT);
		//direction Title
			directionPanel.add(directiontTitle, BorderLayout.NORTH);
			directiontTitle.setPreferredSize(new Dimension(250, 100));
			directiontTitle.setFont(new Font("DFKai-SB", Font.BOLD, 20));
		//direction ComboBox
            String[] options = {"想學語言","中文"};
			JComboBox directiontComboBox =new JComboBox<>(options);
			directionPanel.add(directiontComboBox, BorderLayout.CENTER);
			JComboBox.setEditable(false);
			directiontComboBox.setPreferredSize(new Dimension(250, 100));
			directiontComboBox.setFont(new Font("DFKai-SB", Font.BOLD, 20));

			
			


	}
}
