package Array;
import java.util.Scanner;
public class Array17 {
	public static int indexElement(int[] ar,int k)
	{
		for(int i=0;i<ar.length;i++)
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
		int res=indexElement(ar,k);
		System.out.print(res);
	}
}
//Given an array of n integer and an integer value k         input:5    2 3 6 1 5 4    k=5
//write a program to print the index of k in the array      output:index 4
