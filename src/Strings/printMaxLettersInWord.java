package Strings;

public class printMaxLettersInWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String word = "executive";
int count = 0;
for(int i=0; i<word.length(); i++)
{
	if(word.charAt(i) == 'e')
	{
		count++;
	}
}
System.out.println(count);	
}

}
