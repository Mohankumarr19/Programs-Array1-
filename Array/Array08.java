package Array;
import java.util.Scanner;
public class Array08 {
	public static int sumOfArray(int[] ar)
	{
		int sum=0;
		for(int i=0;i<ar.length;i++)
		{
			sum=sum+ar[i];	
		}
		return sum;
	}
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int [] ar=new int[n];
		for(int i=0;i<ar.length;i++)
		{
			ar[i]=scan.nextInt();
			
		}
		int res=sumOfArray(ar);
		System.out.println(res);
		
	}

}
//Sum of all the elements present in the array
