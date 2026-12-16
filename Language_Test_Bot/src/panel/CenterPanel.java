package panel;
import javax.swing.*;import java.util.function.Consumer;
import javax.swing.border.Border;
import java.util.ArrayList;
import java.util.Random;
import java.awt.*;
import model.*;

public class CenterPanel extends JPanel {
	//CSV list
	private ArrayList<Word> wordList = new ArrayList<>();
	//settings
	private int totalQuestions;
	private boolean reverse;
	//question vocabulary
	private Word currentQuestion;
	private JLabel vocTest;
	private String correctAnswer;
	private int correctCount=0;
	private int currentQuestionNumber = 0;
	private Consumer<Integer> scoreListener;
	JPanel centerPanel = new JPanel();
	JLabel answerSubmit= new JLabel("",SwingConstants.CENTER);
	JLabel answerNotice= new JLabel("",SwingConstants.CENTER);

	JTextField answerField = new JTextField(50);
	  // Create a submit system
    private void submitAnswer() {
    	String answer=answerField.getText();
    	answer=answer.trim();
    	answerField.setText("");
    	if(currentQuestionNumber<totalQuestions) {
    	if(answer.isEmpty()) {
    		answerSubmit.setText("未輸入答案");
    		answerField.requestFocusInWindow();
    	}
    	else {
    	answerSubmit.setText("送出答案: "+answer);
    	if (answer.equals(correctAnswer)) {
    	    answerNotice.setText("答對了！");
    		correctCount++;
        	currentQuestionNumber++;
        	if (scoreListener != null) {
        	    scoreListener.accept(correctCount);
        	}

    		}
    	else {
    	    answerNotice.setText("答錯了！"+"答案是: "+correctAnswer);
        	currentQuestionNumber++;

    	}
    	answerField.requestFocusInWindow();
    	if(currentQuestionNumber<totalQuestions) {
    	generateQuestion();}else {
    	vocTest.setText("作答完畢");
    	}
    	}
    }
};
		public void setWordList(ArrayList<Word> wordList) {
	    this.wordList = wordList;
		}
	//get CSV file
		

	//set a panel
	public CenterPanel(){
		setLayout(new BorderLayout());
		setBackground(new Color(176, 176, 184));
		setPreferredSize(new Dimension(900, 900));
		
		//set a border line
        Border line = BorderFactory.createMatteBorder(0, 0, 1, 0, Color.black);
        Border padding = BorderFactory.createEmptyBorder(10, 10, 10, 10);
        
	//create a JLabel
		vocTest= new JLabel("等待單字",SwingConstants.CENTER);
		vocTest.setFont(new Font("DFKai-SB", Font.BOLD, 100));
		add(vocTest, BorderLayout.NORTH);
		vocTest.setPreferredSize(new Dimension(900, 300));
		
        vocTest.setBorder(BorderFactory.createCompoundBorder(line, padding));
   //create center
        
        centerPanel.setLayout(new BorderLayout());
        add(centerPanel, BorderLayout.CENTER);
        centerPanel.setBackground(new Color(176, 176, 184));
        centerPanel.setPreferredSize(new Dimension(900, 300));
        centerPanel.setBorder(BorderFactory.createCompoundBorder(line, padding));
   //create a is_anwser_correct
        centerPanel.add(answerNotice, BorderLayout.NORTH);
        answerNotice.setFont(new Font("DFKai-SB", Font.BOLD, 30));
        answerNotice.setPreferredSize(new Dimension(900, 50));
   //create a Text field
        
        centerPanel.add(answerField, BorderLayout.CENTER);
        answerField.setPreferredSize(new Dimension(900, 200));
        answerField.setFont(new Font("DFKai-SB", Font.BOLD, 70));
        answerField.setHorizontalAlignment(JTextField.CENTER);
        answerField.setBorder(BorderFactory.createCompoundBorder(line, padding));
  //create a output
        centerPanel.add(answerSubmit, BorderLayout.SOUTH);
        answerSubmit.setFont(new Font("DFKai-SB", Font.BOLD, 30));
        answerSubmit.setPreferredSize(new Dimension(900, 50));
        
  //create a submit button
        JButton submitButton= new JButton("送出答案");
        add(submitButton, BorderLayout.SOUTH);
        submitButton.setPreferredSize(new Dimension(900, 150));
        submitButton.setBackground(new Color(176, 176, 184));
  // Create a submit system

  // let button can be use
        submitButton.addActionListener(e->{
        	submitAnswer();
        });
        answerField.addActionListener(e -> {
        	submitAnswer();
        });
        
	}
	//get setting to know game setting
	public void startTest(TestSettings settings) {
		if (wordList.isEmpty()) {
			answerNotice.setText("請先載入單字");
		    return;
		}
		totalQuestions=settings.getQuestionCount();
		reverse=settings.isReverse();
		correctCount = 0;
		if (scoreListener != null) {
		    scoreListener.accept(correctCount);
		}
		currentQuestionNumber = 0;
		answerNotice.setText("");
		answerSubmit.setText("");
		answerField.setText("");
		generateQuestion();
		
	}
	private void generateQuestion() {
		Random random = new Random();
		int index = random.nextInt(wordList.size());
		currentQuestion = wordList.get(index);
		if (reverse) {
			vocTest.setText(currentQuestion.getChinese());
			correctAnswer=currentQuestion.getWord();
		} else {
			vocTest.setText(currentQuestion.getWord());
			correctAnswer=currentQuestion.getChinese();
		}
	}
	public  int getScore() {
		return correctCount;
	}
	public void setScoreListener(Consumer<Integer> listener) {
	    this.scoreListener = listener;
	}
}
