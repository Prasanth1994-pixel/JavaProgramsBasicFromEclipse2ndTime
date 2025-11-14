package Strings;

public class reverseTheWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String word = "Selenium";
		for(int i=word.length()-1; i>=0; i--)
		{
			System.out.print(word.charAt(i));
		}
	}

}
