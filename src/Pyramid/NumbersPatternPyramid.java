package Pyramid;

public class NumbersPatternPyramid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
for(int i=1; i<=10; i++)
{
	for(int j=i; j<=i; j++)
	{
		System.out.print(" ");
	}
	for(int k=1; k<=i; k++)
	{
		System.out.print(k + " ");
	}
	System.out.println();
}
	}

}
