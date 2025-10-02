package Array;

import java.util.Scanner;

public class Array19 {
	public static int middleOccurence(int[] ar,int k)
	{
		int count=0;
		for(int i=0;i<ar.length;i++)
		{
			if(ar[i]==k)
			{
				count++;
				if(count==2)
				{
					return i;
				}
				
				
			}
		}
		return -1;
	}

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int [] ar=new int[n];
		for(int i=0;i<ar.length;i++)
		{
			ar[i]=scan.nextInt();
		}
		int k=scan.nextInt();
		int res=middleOccurence(ar,k);
		System.out.print(res);
	}

}
