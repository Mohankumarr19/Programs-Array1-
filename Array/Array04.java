package Array;

import java.util.Scanner;

public class Array04 {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the numbers:");
		int n=scan.nextInt();
		int [] ar=new int[n];
		System.out.println("Enter the values:");
		for(int i=0;i<ar.length;i++)
		{
			//stored
			ar[i]=scan.nextInt();
		}
		System.out.println("Numbers are");
		for(int i=ar.length/2+1;i<ar.length;i++)          //print first half numbers 1 2 3 4 5 6 7
		{                                         //output:4 5 6 7
			                              //output:5 6 7  initial condition i<ar.length/2+1
			
			System.out.print(ar[i]+" ");   
		}
	}

}
