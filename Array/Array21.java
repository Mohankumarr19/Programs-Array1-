package Array;
import java.util.Scanner;
public class Array21 {
	public static void sumArrayMinMaxAll(int [] ar)
	{
		int sum=sumOfArray(ar);
		for(int i=0;i<ar.length;i++)
		{
			System.out.println(sum-ar[i]);
			
		}
		
	}
	public static int sumOfArray(int[] ar)
	{
		int sum=0;
		for(int i=0;i<ar.length;i++)
		{
			sum=sum+ar[i];	
		}                      //WRITE A PROGRAM TO PRINT SUM OF all the elements N-1 ELEMENTS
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
		sumArrayMinMaxAll(ar);
		

	}

}
