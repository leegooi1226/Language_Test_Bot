package panel;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import manager.CSVManager;
import model.Word;
import java.util.function.Consumer;


// Class of left panel
public class LeftPanel extends JPanel {
	// Store CSV data
	private ArrayList<Word> wordList = new ArrayList<>();
	private ArrayList<ArrayList<Word>> fileWordLists = new ArrayList<>();
	private ArrayList<File> loadedFiles = new ArrayList<>();
	private Consumer<ArrayList<Word>> wordListListener;
	// Store current selected words
	private ArrayList<Word> currentWordList = new ArrayList<>();
	public void setWordListListener(Consumer<ArrayList<Word>> listener) {
	    this.wordListListener = listener;
	}
    public LeftPanel() {
    	// Set a CSV manager
    	CSVManager csvManager = new CSVManager();
        // Set a panel
        setLayout(new BorderLayout());
        setBackground(new Color(176, 176, 184));
        setPreferredSize(new Dimension(250, 900));
     // Set a button
        JButton loadButton = new JButton("載入 CSV");
        JButton deleteButton = new JButton("刪除選取項目");

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 5, 0));

        buttonPanel.add(loadButton);
        buttonPanel.add(deleteButton);

        loadButton.setPreferredSize(new Dimension(160, 50));
        deleteButton.setPreferredSize(new Dimension(90, 50));

        add(buttonPanel, BorderLayout.NORTH);
        loadButton.setFont(new Font("DFKai-SB", Font.BOLD, 13));
        deleteButton.setFont(new Font("DFKai-SB", Font.BOLD, 13));


        // Set a list
        DefaultListModel<String> fileListModel = new DefaultListModel<>();
        JList<String> fileList = new JList<>(fileListModel);
        
        fileList.setBackground(new Color(122, 173, 255));

        add(new JScrollPane(fileList), BorderLayout.CENTER);
     // Switch current word list
        fileList.addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int index = fileList.getSelectedIndex();

                if (index != -1) {
                    currentWordList = fileWordLists.get(index);
                } else {
                    currentWordList = new ArrayList<>();
                }
            	if (wordListListener != null) {
            	    wordListListener.accept(getCurrentWordList());
            	}
            }
        });

        // Set a status label
        JLabel statusLabel = new JLabel("尚未載入檔案");

        statusLabel.setPreferredSize(new Dimension(250, 60));
     // Set a bottom panel
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BorderLayout());

        // Set top image
        ImageIcon topIcon = new ImageIcon(
            getClass().getResource("/images/spg.jpg")
        );

        JLabel imageLabel0 = new JLabel(topIcon);
        imageLabel0.setHorizontalAlignment(JLabel.CENTER);

        // Set center image
        ImageIcon icon = new ImageIcon(
            getClass().getResource("/images/logo.png")
        );

        JLabel imageLabel = new JLabel(icon);
        imageLabel.setHorizontalAlignment(JLabel.CENTER);

     // Add components
        bottomPanel.add(imageLabel0, BorderLayout.NORTH);
        bottomPanel.add(imageLabel, BorderLayout.CENTER);
        bottomPanel.add(statusLabel, BorderLayout.SOUTH);
        statusLabel.setFont(new Font("DFKai-SB", Font.BOLD, 20));

        // Add bottom panel to left panel
        add(bottomPanel, BorderLayout.SOUTH);
        // Set a loader to open csv
        JFileChooser fileChooser = new JFileChooser();

        // Set a file filter to only use csv
        FileNameExtensionFilter filter =
            new FileNameExtensionFilter("CSV 檔案 (*.csv)", "csv");

        fileChooser.setFileFilter(filter);
        fileChooser.setMultiSelectionEnabled(true);


        // Let loadButton can load the file
        loadButton.addActionListener(e -> {

            int result = fileChooser.showOpenDialog(this);
            int successCount = 0;
            if (result == JFileChooser.APPROVE_OPTION) {

                File[] files = fileChooser.getSelectedFiles();
                for (File file : files) {
                    try {
                        ArrayList<Word> loadedWords = csvManager.loadCSV(file, true);

                        wordList.addAll(loadedWords);

                        loadedFiles.add(file);
                        fileWordLists.add(loadedWords);

                        successCount++;

                        fileListModel.addElement(file.getName());
                    } catch (IOException ex) {
                        statusLabel.setText("CSV 讀取失敗：" + file.getName());
                        ex.printStackTrace();
                    }
                }
                
                if(successCount>0) {
                statusLabel.setText("成功載入 " + successCount + " 個檔案");
                }
                else {
                    statusLabel.setText("檔案讀取失敗");
                }
                
            }
            else {

                statusLabel.setText("取消載入");

            }

        });


        // Set a button to delete
        deleteButton.addActionListener(e -> {

            int index = fileList.getSelectedIndex();

            if (index != -1) {

    String fileName = fileListModel.getElementAt(index);

    // Get the words belonging to this file
    ArrayList<Word> removedWords = fileWordLists.get(index);

    // Remove the words
    wordList.removeAll(removedWords);

    // Remove the file records
    loadedFiles.remove(index);
    fileWordLists.remove(index);

    // Remove the file from the list
    fileListModel.removeElementAt(index);
 // Reset current word list
    currentWordList = new ArrayList<>();

    statusLabel.setText("已移除：" + fileName);

} else {
    statusLabel.setText("請先選擇要刪除的檔案");
}

        });
    }
 // Get current word list
    public ArrayList<Word> getCurrentWordList() {
        return new ArrayList<>(currentWordList);
    }
}