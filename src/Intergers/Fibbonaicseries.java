package Intergers;

public class Fibbonaicseries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int A = 4; //10,16,26,36
		int B = 6;
		for(int i=0; i<=10; i++)
		{
			int sum = A + B;
			A = B;
			B = sum;
			System.out.println(sum);
		}

	}

}
