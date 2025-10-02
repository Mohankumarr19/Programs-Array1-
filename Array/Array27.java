package Array;
import java.util.Scanner;
public class Array27 {
	public static int smallestProduct(int []arr)
	{
		int largest=Integer.MIN_VALUE;
		int secondLargest=Integer.MIN_VALUE;
		int smallest=Integer.MAX_VALUE;
		int secondSmallest=Integer.MAX_VALUE;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>largest)
			{
				secondLargest=largest;
				largest=arr[i];
			}
			else if(arr[i]>secondLargest)  
			{
				secondLargest=arr[i];
			}
			if(arr[i]<smallest)
			{
				secondSmallest=smallest;
				smallest=arr[i];
			}
			else if(arr[i]<secondSmallest)  
			{
				secondSmallest=arr[i];
			}
		}
		int max1=largest * secondLargest;
		int max2=smallest * secondSmallest;
		int max3=largest * smallest;
		if(max1>=max2 && max1>=max3)
		{
			return max1;
		}
		else if(max2>=max1 && max2>=max3)
		{
			return max2;
		}
		else
		{
			return max3;
		}
	}
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int[] arr=new int[n];
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=scan.nextInt();
		}
		int res=smallestProduct(arr);
		System.out.println(res);	
	}
}
//Product of pairs in which find the minimum(smallest) product in an array
