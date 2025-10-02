package Array;

import java.util.Scanner;

public class Array05 {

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
		for(int i=0;i<ar.length;i++) 
		{
			if(i%2!=0)                           //TO print even index
			{
			System.out.print(ar[i]+" "); 
			}                                   // To print odd index if(i%2!=0)
		}

	}

}
