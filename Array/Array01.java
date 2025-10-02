package Array;

import java.util.Scanner;

public class Array01 {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the numbers:");
		int n=scan.nextInt();
		int [] ar=new int[n];
		for(int i=0;i<ar.length;i++)
		{
			//stored
			System.out.println("Enter the values:");
			ar[i]=scan.nextInt();
		}
		System.out.println("Numbers are");
		for(int i=0;i<ar.length;i++)
		{
			
			System.out.print(ar[i]+" ");   //Stored and print the array elements
		}

	}

}
