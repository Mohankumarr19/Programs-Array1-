package Array;

import java.util.Scanner;

public class Array12 {
	public static int smallestElement(int[] ar)
	{
		int min=ar[0];
		for(int i=0;i<ar.length;i++)
		{
			if(ar[i]<min)
			{
				min=ar[i];
			}
		}
		return min;
	}

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);      //Smallest element in an array
		int n=scan.nextInt();
		int [] ar=new int[5];
		for(int i=0;i<ar.length;i++)
		{
			ar[i]=scan.nextInt();
		}
		int res=smallestElement(ar);
		System.out.println(res);
	}

}
