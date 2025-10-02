package Array;
import java.util.Scanner;
public class Array13 {	
	public static int indexOfMax(int[] ar)
	{
		int max=ar[0];
		int index=0;
		for(int i=0;i<ar.length;i++)
		{
			if(ar[i]>max)
			{
				max=ar[i];
				index=i;
			}
		}
		return index;
	}
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int[] ar=new int[n];
		for(int i=0;i<ar.length;i++)
		{
			ar[i]=scan.nextInt();
		}
		int res=indexOfMax(ar);
		System.out.println(res);
	}
}
//write a program to print largest element index in ar array
//input: 3 5 2 7 4          output:3
