package Array;
import java.util.Scanner;
public class Array09 {
	public static int sumOfArray(int[] ar)
	{
		int sum=0;
		for(int i=0;i<ar.length;i++)
		{
			if(ar[i]%2==0)
			{
			  sum=sum+ar[i];	
			}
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
//Sum of all the even elements in array if(ar[i]%2==0)
//Sum of all the odd elements in array if(ar[i]%2!=0)