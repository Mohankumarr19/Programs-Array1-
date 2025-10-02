package Array;
import java.util.Scanner;
public class Array20 {
	public static void sumArrayMinMax(int [] ar)
	{
		int sum=sumOfArray(ar);
		int max=largestElement(ar);
		int min=smallestElement(ar);
		
		System.out.println(sum-max);
		System.out.println(sum-min);
	}
	public static int sumOfArray(int[] ar)
	{
		int sum=0;
		for(int i=0;i<ar.length;i++)
		{
			sum=sum+ar[i];	
		}                      //WRITE A PROGRAM TO PRINT THE MAX AND MIN SUM OF N-1 ELEMENTS
		return sum;
	}
	public static int largestElement(int[] ar)
	{
		int max=ar[0];         
		for(int i=0;i<ar.length;i++)
		{
			if(ar[i]>max)
			{
				max=ar[i];
			}
		}
		return max;
	}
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
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int [] ar=new int[n];
		for(int i=0;i<ar.length;i++)
		{
			ar[i]=scan.nextInt();
		}
		sumArrayMinMax(ar);
	}
}
