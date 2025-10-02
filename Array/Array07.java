package Array;

import java.util.Scanner;

public class Array07 {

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
		for(int i=0;i<ar.length/2;i++) 
		{
			if(ar[i]%2==0)                           //TO print even element in array half number
			{
			System.out.print(ar[i]+" "); 
			}                                   // To print odd element in array if(ar[i]%2!=0) half number
		}

	}

}
