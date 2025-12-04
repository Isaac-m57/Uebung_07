package h2;

import java.util.Arrays;

public class H2_main 
{
	public static void main(String[]args) 
	{
		int[] a= {1,2,3,4,5,6,7,8,9,10};
		int[] b= {1,2,3,4,5,6,7,8,9,10};
		System.out.println(Arrays.toString(change(a,b,0,10)));
	}
	public  static int[] change(int[] a, int[] b,int start, int end) 
	{
		int c[] = {};
		
		if(a.length==b.length) 
		{
			if(end>start) 
			{
				if(Arrays.compare(a,b)==0) 
				{
					Arrays.sort(a);
					int d=0;
					c= new int[a.length-1];
					for(int i=start;i<end-1;i++) 
					{
						c[d]=a[i];
						d++;
					}
				}
				else 
				{
					c = new int[a.length];
					for(int i=0;i<a.length;i++) 
					{
						c[i]=a[i];
					}
				}
			}
		}
		else 
		{
			if(end>start) 
			{
				c = new int[a.length];
				for(int i=0;i<a.length;i++) 
				{
					c[i]=a[i];
				}
			}
			
		}
		return c;
	}
}
