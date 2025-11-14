package Strings;

public class checkTheWordIsPalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String word = "noon";
String rev = "";
for(int i=word.length()-1; i>=0; i--)
{
	rev = rev + word.charAt(i);
}
System.out.println(rev);
if(word.equals(rev))
{
	System.out.println("its a palindrome");
}
else
{
	System.out.println("its not a palindrome");
}
	}

}
