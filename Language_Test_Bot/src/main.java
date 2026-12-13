import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
class mainframe extends JFrame{
	private JPanel contentPane;
	
	mainframe(){
	contentPane = new JPanel();
	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	setBounds(100,100,1000,700);
	setContentPane(contentPane);
	contentPane.setLayout(new BorderLayout());
	JPanel leftPanel = new JPanel();
	JPanel centerPanel = new JPanel();
	JPanel rightPanel= new JPanel();
	setTitle("LTB");
	setVisible(true);
	contentPane.add(leftPanel, BorderLayout.WEST);
	contentPane.add(centerPanel, BorderLayout.CENTER);
	contentPane.add(rightPanel, BorderLayout.EAST);
	leftPanel.setBackground(Color.black);
	centerPanel.setBackground(Color.white);
	rightPanel.setBackground(Color.black);
	leftPanel.setPreferredSize(new Dimension(333, 700));
	centerPanel.setPreferredSize(new Dimension(333, 700));
	rightPanel.setPreferredSize(new Dimension(333, 700));
 }
}
public class main {
	
	public static void main(String[] args) {
		JFrame mainframe = new mainframe();
		
	}

}
