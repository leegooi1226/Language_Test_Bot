package panel;
import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
public class CenterPanel extends JPanel {
	//set a panel
	public CenterPanel(){
		setLayout(new BorderLayout());
		setBackground(new Color(176, 176, 184));
		setPreferredSize(new Dimension(900, 900));
		
		//set a border line
        Border line = BorderFactory.createMatteBorder(0, 0, 1, 0, Color.black);
        Border padding = BorderFactory.createEmptyBorder(10, 10, 10, 10);
        
	//create a JLabel
		JLabel vocTest= new JLabel("等待單字",SwingConstants.CENTER);
		vocTest.setFont(new Font("Microsoft JhengHei", Font.BOLD, 100));
		add(vocTest, BorderLayout.NORTH);
		vocTest.setPreferredSize(new Dimension(900, 300));
		
        vocTest.setBorder(BorderFactory.createCompoundBorder(line, padding));
   //create center
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BorderLayout());
        add(centerPanel, BorderLayout.CENTER);
        centerPanel.setBackground(new Color(176, 176, 184));
        centerPanel.setPreferredSize(new Dimension(900, 150));
        centerPanel.setBorder(BorderFactory.createCompoundBorder(line, padding));
   //create a Text field
        JTextField answerField = new JTextField(50);
        centerPanel.add(answerField, BorderLayout.NORTH);
        answerField.setPreferredSize(new Dimension(900, 200));
        answerField.setFont(new Font("Microsoft JhengHei", Font.BOLD, 70));
        answerField.setHorizontalAlignment(JTextField.CENTER);
        answerField.setBorder(BorderFactory.createCompoundBorder(line, padding));
  //create a output
        JLabel answerNotice= new JLabel("",SwingConstants.CENTER);
        centerPanel.add(answerNotice, BorderLayout.CENTER);
        answerNotice.setFont(new Font("Microsoft JhengHei", Font.BOLD, 30));
        answerNotice.setPreferredSize(new Dimension(900, 50));
        
  //create a submit button
        JButton submitButton= new JButton("送出答案");
        add(submitButton, BorderLayout.SOUTH);
        submitButton.setPreferredSize(new Dimension(900, 200));
        submitButton.setBackground(new Color(176, 176, 184));
        
  // let button can be use
        submitButton.addActionListener(e->{
        	String answer=answerField.getText();
        	answer=answer.trim();
        	answerField.setText("");
        	if(answer.isEmpty()) {
        		answerNotice.setText("未輸入答案");
        	}else {
        	answerNotice.setText("送出答案: "+answer);
        	}
        });
        
        
	}
}
