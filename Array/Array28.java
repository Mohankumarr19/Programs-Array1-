package Array;
import java.util.Scanner;
public class Array28 {
	public static void arrayPair(int [] arr)
	{
		for(int i=0;i<arr.length-1;i++)
		{
			for(int j=i+1;j<arr.length;j++)
			{
				System.out.println(arr[i]+" "+arr[j]);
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
		arrayPair(arr);			
	}
}
//To print all the array pairs present in the array
