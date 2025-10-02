package Array;
import java.util.Scanner;
public class Array11 {
	public static int largestElement(int[] ar)
	{
		int max=ar[0];         //0                //Integer.Min_value;
		for(int i=0;i<ar.length;i++)
		{
			if(ar[i]>max)
			{
				max=ar[i];
			}
		}
		return max;
	}
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int [] ar=new int[5];
		for(int i=0;i<ar.length;i++)
		{
			ar[i]=scan.nextInt();
		}
		int res=largestElement(ar);
		System.out.println(res);
	}
}
//To print the largest element present in the array