package Array;

import java.util.Scanner;

public class Array10 {
	public static int productOfArray(int[] ar)
	{
		int product=1;
		for(int i=0;i<ar.length;i++)
		{
			if(ar[i]%2==0)                       //To print the product of even numbers
		    {                                //To print the product of odd numbers if(ar[i]%2!=0)
			  product=product*ar[i];	
			}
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
		int res=productOfArray(ar);
		System.out.println(res);	

	}

}
