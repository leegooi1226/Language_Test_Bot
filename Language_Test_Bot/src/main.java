import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

import java.awt.*;
import java.io.*;


// Class of frame
class mainframe extends JFrame {

    private JPanel contentPane;

    mainframe() {

        // Set a frame
        contentPane = new JPanel();

        setTitle("LTB");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 1400, 700);
        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout());


        // Set a panel
        JPanel leftPanel = new JPanel();
        JPanel centerPanel = new JPanel();
        JPanel rightPanel = new JPanel();

        contentPane.add(leftPanel, BorderLayout.WEST);
        contentPane.add(centerPanel, BorderLayout.CENTER);
        contentPane.add(rightPanel, BorderLayout.EAST);

        leftPanel.setBackground(new Color(176, 176, 184));
        centerPanel.setBackground(new Color(176, 176, 184));
        rightPanel.setBackground(new Color(176, 176, 184));

        leftPanel.setPreferredSize(new Dimension(250, 900));
        rightPanel.setPreferredSize(new Dimension(250, 900));


        // Set a button
        JButton loadButton = new JButton("載入 CSV");
        JButton deleteButton = new JButton("刪除選取項目");

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 5, 0));

        buttonPanel.add(loadButton);
        buttonPanel.add(deleteButton);

        loadButton.setPreferredSize(new Dimension(160, 50));
        deleteButton.setPreferredSize(new Dimension(90, 50));

        leftPanel.add(buttonPanel, BorderLayout.NORTH);


        // Set a list
        DefaultListModel<String> fileListModel = new DefaultListModel<>();
        JList<String> fileList = new JList<>(fileListModel);

        fileList.setBackground(new Color(122, 173, 255));

        leftPanel.add(new JScrollPane(fileList), BorderLayout.CENTER);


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

        // Add bottom panel to left panel
        leftPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        
        bottomPanel.add(imageLabel, BorderLayout.CENTER);
        bottomPanel.add(statusLabel, BorderLayout.SOUTH);

        leftPanel.add(bottomPanel, BorderLayout.SOUTH);
        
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

            if (result == JFileChooser.APPROVE_OPTION) {

                File[] files = fileChooser.getSelectedFiles();

                for (File file : files) {
                    fileListModel.addElement(file.getName());
                }

                statusLabel.setText("成功載入 " + files.length + " 個檔案");

            } else {

                statusLabel.setText("已取消載入");

            }

        });


        // Set a button to delete
        deleteButton.addActionListener(e -> {

            int index = fileList.getSelectedIndex();

            if (index != -1) {

                String fileName = fileListModel.getElementAt(index);

                fileListModel.removeElementAt(index);

                statusLabel.setText("已移除：" + fileName);

            } else {

                statusLabel.setText("請先選擇要刪除的檔案");

            }

        });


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
