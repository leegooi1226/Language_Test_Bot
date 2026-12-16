import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.*;
import panel.*;
import model.TestSettings;



// Class of frame
class mainframe extends JFrame {
	private LeftPanel leftPanel;
	private CenterPanel centerPanel;
	private RightPanel rightPanel;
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
        rightPanel = new RightPanel();

        leftPanel.setWordListListener(
        	    words -> centerPanel.setWordList(words)
        	);
        
        rightPanel.setSettingsListener(settings -> {
            centerPanel.startTest(settings);
        });
        centerPanel.setScoreListener(score -> {
            rightPanel.updateScore(score);
        });
        contentPane.add(leftPanel, BorderLayout.WEST);
        contentPane.add(centerPanel, BorderLayout.CENTER);
        contentPane.add(rightPanel, BorderLayout.EAST);
    //sent word to center
        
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
