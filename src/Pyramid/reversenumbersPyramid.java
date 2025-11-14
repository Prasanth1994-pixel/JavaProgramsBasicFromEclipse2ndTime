package Pyramid;

public class reversenumbersPyramid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
for(int i=10; i>=0; i--)
{
	for(int j=i; j<=10; j++)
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
