package Strings;

public class removeAllSpecialCharInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String word = "#e!x$e%c&u&t*i(v)e_";
String newWord = word.replaceAll("[^0-9;a-z;A-Z]", "");
System.out.println(newWord);
	}

}
