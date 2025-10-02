package Array;
import java.util.Scanner;
public class Array30 {
	public static void arrayPairDifference(int [] arr,int k)
	{
		for(int i=0;i<arr.length-1;i++)
		{
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i]-arr[j]==k || arr[j]-arr[i]==k) // condition 2 print -ve as +ve no
				{
					System.out.println(arr[i]+" "+arr[j]);
				}
			}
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
		int k=scan.nextInt();
		arrayPairDifference(arr,k);
	}
}
//To print all the pairs present in the array whose Difference is equal to k