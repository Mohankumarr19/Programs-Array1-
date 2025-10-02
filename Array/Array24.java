package Array;
import java.util.Scanner;
public class Array24 {
		public static int secondSmallest(int [] arr)
		{
			int p=Integer.MAX_VALUE;
			int vp=Integer.MAX_VALUE;
			for(int i=0;i<arr.length;i++)
			{
				if(arr[i]<p)
				{
					vp=p;
					p=arr[i];
				}
				else if(arr[i]<vp && arr[i]!=p)  //ar[i]!p this condition remove the duplicate 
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
			int res=secondSmallest(arr);
			System.out.println(res);
		}
	}
	//To print the second smallest element in an array