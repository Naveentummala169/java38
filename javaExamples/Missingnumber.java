package javaExamples;
import java.util.*;

public class Missingnumber {
	
	/*public static int getMissingNo(int[] nums, int n)
    {
        int sum = ((n + 1) * (n + 2)) / 2;
        for (int i = 0; i < n; i++)
            sum -= nums[i];
        return sum;
    }

    // Driver code
    public static void main(String[] args)
    {
        int[] arr = { 1, 2, 3, 5 };
        int N = arr.length;
        System.out.println(getMissingNo(arr, N));
    }
    */
	
	//2
	public static int MissingNumber(int[] arr) 
	{
		
		int n=arr.length+1;
		int sum1=((n)*(n+1))/2;
		int sum2 =0;
		for(int i=0;i<arr.length;i++)
		
			sum2+=arr[i];
			return sum1-sum2;
	}
		
		public static void main(String[] args)
	    {
	        int[] arr = { 1, 2, 4, 5,6 };
	        System.out.println(MissingNumber(arr));
		}
    
	}




