package Strings;

public class printTheLargestWordInSentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String Sentence = "Print the Largest word in the sentence";
		String[] words = Sentence.split(" ");
		String LargestWord = "";
		for(String word : words)
		{
			if(word.length() > LargestWord.length())
			{
				LargestWord = word;
			}
		}
		System.out.println("The largest word in the sentence is " + LargestWord);
	}

}
