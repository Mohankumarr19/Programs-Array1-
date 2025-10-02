package Array;
import java.util.Scanner;
public class Array32 {
	public static void arrayPairFirst(int [] arr)
	{
		for(int i=0;i<arr.length-1;i++)
		{
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i]%2==0 && arr[j]%2!=0)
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
		arrayPairFirst(arr);
	}
}
//In the pair first pair of element is even than second pair if(arr[i]%2==0  && arr[j])
//In the pair second pair of element is largest than first pair if(arr[i]%2!=0<arr[j]%2==0)