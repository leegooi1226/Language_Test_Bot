package panel;
import javax.swing.*;
import java.util.function.Consumer;
import javax.swing.border.Border;
import java.awt.*;
import model.TestSettings;

public class RightPanel extends JPanel {
	private int questionCount;
	private boolean language;
	private Consumer<TestSettings> settingsListener;
	private JLabel countScoreLabel;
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
		
			countScoreLabel= new JLabel("0",SwingConstants.CENTER);
			countScoreLabel.setFont(new Font("DFKai-SB", Font.BOLD, 30));
			scorePanel.add(countScoreLabel, BorderLayout.CENTER);
			
			countScoreLabel.setBorder(BorderFactory.createCompoundBorder(line, padding));
		//option bar
			JPanel directionPanel = new JPanel();
			directionPanel.setLayout(new BorderLayout());
			directionPanel.setPreferredSize(new Dimension(250, 100));

			optionPanel.add(directionPanel, BorderLayout.NORTH);
		//direction Title
			JLabel directiontTitle=new JLabel("出題語言",SwingConstants.LEFT);
			directionPanel.add(directiontTitle,BorderLayout.NORTH);
			directiontTitle.setFont(new Font("DFKai-SB", Font.BOLD, 20));
		//direction ComboBox
            JToggleButton directionButton =new JToggleButton("學習語言 ->  中文  ");
            directionPanel.add(directionButton, BorderLayout.CENTER);
            directionButton.setFont(new Font("DFKai-SB", Font.BOLD, 20));
        //questionCount
			JPanel questionCountPanel = new JPanel();
			questionCountPanel.setLayout(new BorderLayout());
			questionCountPanel.setPreferredSize(new Dimension(250, 50));
			optionPanel.add(questionCountPanel, BorderLayout.CENTER);

			JLabel questionCountTitle=new JLabel("請輸入答題題數",SwingConstants.LEFT);
			questionCountPanel.add(questionCountTitle, BorderLayout.NORTH);
			questionCountTitle.setPreferredSize(new Dimension(250, 25));
			questionCountTitle.setFont(new Font("DFKai-SB", Font.BOLD, 20));

            JTextField questionCountField = new JTextField();
            questionCountPanel.add(questionCountField, BorderLayout.CENTER);
            questionCountField.setPreferredSize(new Dimension(250, 25));
            questionCountField.setFont(new Font("DFKai-SB", Font.BOLD, 20));


        //set a changer button
            directionButton.addActionListener(e -> {
                if (directionButton.isSelected()) {
                    directionButton.setText("學習語言 <-  中文  ");
                } else {
                    directionButton.setText("學習語言 ->  中文  ");
                }
            });
            startButton.addActionListener(e -> {
            	//get count
            	String input = questionCountField.getText();
            	questionCount = Integer.parseInt(input);
            	language = directionButton.isSelected();
                TestSettings settings = new TestSettings(language, questionCount);
                if (settingsListener != null) {
                    settingsListener.accept(settings);
                }
            });

	}

	public void setSettingsListener(Consumer<TestSettings> listener) {
	    this.settingsListener = listener;

	}
	public void updateScore(int score) {
	    countScoreLabel.setText(String.valueOf(score));
	}
}
