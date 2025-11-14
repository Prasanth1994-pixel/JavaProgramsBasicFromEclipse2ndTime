package Intergers;

public class differenceBetweenTheListAndPrintMaxNumber {

	public static void main(String[] args) {
		int[] array = {12,24,45,56,67,78,90};
		int MaxDiff = 0;
		for(int i=0; i<array.length-1; i++)
		{
			int newArray = array[i+1] - array[i];
			if(newArray > MaxDiff)
			{
				MaxDiff = newArray;
			}
		}
		System.out.println(MaxDiff);

	}

}
