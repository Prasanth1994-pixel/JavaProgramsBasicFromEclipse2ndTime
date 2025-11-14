package Intergers;

public class AddAllNumbersInList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] num = new int[1000];
		int add = 0;
		for(int i=0; i<num.length; i++)
		{
			num[i] = i + 1;
			add = add + num[i];
		}
		System.out.println(add);

	}

}
