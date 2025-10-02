package Array;
import java.util.Scanner;
public class Array15 {
	public static int countOccurence(int[] ar,int k)
	{
		int count=0;
		for(int i=0;i<ar.length;i++)
		{
			if(ar[i]==k)
			{
				count++;
			}
		}
		return count;	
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
		int res=countOccurence(ar,k);
		System.out.print(res);
	}
}
//Given an array of n integer and an integer value k      input:5   3 7 2 7 1    k=7   output:2
//write a program to print the number of occurence of k in the array

