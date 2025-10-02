
package Array;
import java.util.Scanner;
public class Array16 {
	public static int countOccurence(int[] ar,int k)
	{
		int count=0;
		for(int i=0;i<ar.length;i++)
		{
			if(ar[i]==k)     //Two methods are use largestelement and countoccurence
			{
				count++;
			}
		}
		return count;	
	}
	public static int largestElement(int[] ar)
	{
		int max=ar[0];                        
		for(int i=0;i<ar.length;i++)
		{
			if(ar[i]>max)
			{
				max=ar[i];
			}
		}
		return max;
	}
	public static void main(String[] args) {       //input:5   4 8 8 6 3    output:2
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int [] ar=new int[n];
		for(int i=0;i<ar.length;i++)
		{
			ar[i]=scan.nextInt();
		}
		int k=largestElement(ar);
		int res=countOccurence(ar,k);
		System.out.print(res);	
	}
}
//Program to print the largest element occurence in an array
