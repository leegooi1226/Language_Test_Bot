package manager;

import java.io.*;
import java.util.ArrayList;

import model.Word;
public class CSVManager {
	public ArrayList<Word> loadCSV(File file, boolean hasHeader) throws IOException {
		BufferedReader br = new BufferedReader(new FileReader(file));
		ArrayList<Word> wordList = new ArrayList<>();

		// Skip the first line
		if (hasHeader) {
		    br.readLine();
		}
		String line;
		while ((line = br.readLine()) != null) {
			String[] data = line.split(",");
			Word word = new Word(data[0], data[1]);

			wordList.add(word);
		}
		br.close();
		return wordList;
	}
}
