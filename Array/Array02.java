package Array;

import java.util.Scanner;

public class Array02 {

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
		for(int i=ar.length-1;i>=0;i--)          //Numbers in reverse order
		{
			
			System.out.print(ar[i]+" ");   
		}


	}

}
