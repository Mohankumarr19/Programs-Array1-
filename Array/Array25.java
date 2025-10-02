package Array;
import java.util.Scanner;
public class Array25 {
	public static int largestSum(int [] arr)
	{
		int p=Integer.MIN_VALUE;
		int vp=Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>p)
			{
				vp=p;
				p=arr[i];
			}
			else if(arr[i]>vp)  
				
			{
				vp=arr[i];
			}
		}
		return p+vp;
	}	
		public static void main(String[] args) {
			Scanner scan=new Scanner(System.in);
			int n=scan.nextInt();
			int[] arr=new int[n];
			for(int i=0;i<arr.length;i++)
			{
				arr[i]=scan.nextInt();
			}
			int res=largestSum(arr);
			System.out.println(res);
		}	
	}
//find the sum of pairs of largest sum in array elements change return condition p+vp;
//find the sum of pairs of smallest sum in array elements change MAX_VALUE and < less than
