package model;

public class Word {
	private String word;
	private String chinese;
	public Word(String word, String chinese) {
	    this.word = word;
	    this.chinese = chinese;
	    
	}
	//getter
	public String getWord() {
	    return word;
	}

	public String getChinese() {
	    return chinese;
	}
}
