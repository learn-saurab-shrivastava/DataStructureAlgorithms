package com.source.algo;

public class KadaneMaximumSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] a = {-2, -3, 4, -1, -2, 1, 5, -3};
        System.out.println("Maximum contiguous sum is " +
                                       maxSubArraySum(a));
	}
	
	public static int maxSubArraySum(int arr[]) {
		int sum = 0;
		int MaxSum = arr[0];
		
		for(int i=0;i<arr.length;i++) {
			
			sum = sum+arr[i];
			
			if(MaxSum < sum) {
				MaxSum = sum;
			}
			
			if(sum < 0)
				sum =0;
		}
		
		
		return MaxSum;
	}

}
/*
Initialize:
    max_so_far = INT_MIN
    max_ending_here = 0

Loop for each element of the array
  (a) max_ending_here = max_ending_here + a[i]
  (b) if(max_so_far < max_ending_here)
            max_so_far = max_ending_here
  (c) if(max_ending_here < 0)
            max_ending_here = 0
return max_so_far
*/
