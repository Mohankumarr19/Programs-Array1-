package Array;
import java.util.Scanner;
public class Array23 {
	public static int secondLargest(int [] arr)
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
			else if(arr[i]>vp && arr[i]!=p)  //ar[i]!p this condition remove the duplicate 
			{
				vp=arr[i];
			}
		}
		return vp;
	}
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int[] arr=new int[n];
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=scan.nextInt();
		}
		int res=secondLargest(arr);
		System.out.println(res);
	}
}
//To print the second largest element in an array
