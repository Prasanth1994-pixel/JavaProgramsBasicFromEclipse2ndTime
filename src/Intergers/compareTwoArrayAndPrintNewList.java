package Intergers;

import java.util.ArrayList;

public class compareTwoArrayAndPrintNewList {

	public static void main(String[] args) {
		int[] array1 = {12,24,45,56,67,78,90};
		int[] array2 = {12,2,4,56,67,7,90};
		ArrayList<Integer> a1 = new ArrayList<Integer>();
		for(int i=0; i<array1.length; i++)
		{
			if(array1[i] == array2[i])
			{
				a1.add(array1[i]);
			}
		}
		System.out.println(a1);
	}

}
