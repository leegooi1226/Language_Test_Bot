import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.util.ArrayList;
import java.awt.*;
import java.io.*;
import panel.*;
import model.Word;


// Class of frame
class mainframe extends JFrame {
	private LeftPanel leftPanel;
	private CenterPanel centerPanel;
    private JPanel contentPane;

    mainframe() {

        // Set a frame
        contentPane = new JPanel();

        setTitle("LTB");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 1400, 800);
        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout());
     // Set a panel
        leftPanel = new LeftPanel();
        centerPanel = new CenterPanel();
        
        JPanel rightPanel = new JPanel();

        contentPane.add(leftPanel, BorderLayout.WEST);
        contentPane.add(centerPanel, BorderLayout.CENTER);
        contentPane.add(rightPanel, BorderLayout.EAST);

        
        rightPanel.setBackground(new Color(0, 176, 184));
        rightPanel.setPreferredSize(new Dimension(250, 800));
        
        // Set visible
        setVisible(true);

    }

}


// Main class
public class main {

    public static void main(String[] args) {

        JFrame mainframe = new mainframe();

    }

}
