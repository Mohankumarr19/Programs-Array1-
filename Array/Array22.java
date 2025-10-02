package Array;
import java.util.Scanner;
public class Array22 {
	public static int[] productRes(int[] ar)
	{
		int prod=productOfArray(ar);
		int [] res=new int[ar.length];
		for(int i=0;i<ar.length;i++)
		{
			res[i]=prod/ar[i];
		}
		return res;
		//TO PRINT RESULTANT ARRAY WITH THE PRODUCT OF N-1 ELEMENTS STORED IN res
	}
	public static int productOfArray(int[] ar)
	{
		int product=1;
		for(int i=0;i<ar.length;i++)
		{                              
			  product=product*ar[i];		
		}
		return product;
	}
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int [] ar=new int[n];
		for(int i=0;i<ar.length;i++)
		{
			ar[i]=scan.nextInt();
		}
		
			int[] res=productRes(ar);
			System.out.println(java.util.Arrays.toString(res));	
		}
	}		
