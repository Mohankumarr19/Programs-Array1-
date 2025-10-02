package Array;

import java.util.Scanner;

public class Array18 {
	public static int lastOccurence(int[] ar,int k)
	{
		for(int i=ar.length-1;i>=0;i--)
		{
			if(ar[i]==k)
			{
				return i;
			}
		}
		return -1;
	}

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int [] ar=new int[n];
		for(int i=0;i<ar.length;i++)
		{
			ar[i]=scan.nextInt();
		}
		int k=scan.nextInt();
		int res=lastOccurence(ar,k);
		System.out.print(res);

	}
}
//Write a program to print last the occurence of array   input:5    3 6 6 5 4     k=6
//OUTPUT:2