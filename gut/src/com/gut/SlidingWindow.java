package com.gut;

public class SlidingWindow {

	public static void main(String[] args) {
		
		
//		the core of sliding window is removing old element and adding incoming element

//		if we want to find the maximum sum of 3 consecutive elements in an array,
//		instead of calculating the sum of every subarray from scratch, we can reuse the previous window sum.
//		sliding window we can only use at consective array
		
		
//		time complexcity:-o(n)
		
//		initial array
		int[] arr= {2, 1, 5, 1, 3, 2};
		
		
//		size of subarray
		int k=3;
		
//		initialzing  sum, max vaiable
		int sum=0;
		int max=0;
		
		
//		here we need to find initial subarray max for sliding array
		for(int i=0; i<k; i++) {
			
//			i=0--2+ i=1---1+ i=2---5
			sum+=arr[i];//2+1//3+5//8
		}
//		therefore sum=8
//		that we stored at max
		
        max=sum;
         
        
//        now here onwards we do actual sliding windpw
        
//        here i need to start from k(size) util arr.length
         for(int i=k; i<arr.length; i++) {
        	 sum+=arr[i]-arr[i-k];
        	 
//        	 i=k--3 and arr.length =5
//        	 sum=8+arr[3]-arr[3-3]=>8+1-2=>7
        	 
//        	 i=k--3+1=4 and arr.length =5
//        	 sum=7+arr[4]-arr[4-3]=>7+3-1=>9
        	 
//        	 i=k--3+1=4+1=5 and arr.length =5
//        	 sum=9+arr[5]-arr[5-3]=>9+2-5=>6
        	 
        	 if(sum>max) {
        		 
//        		 here it checks 7>8--false
//        		 again loop increment
        		 
//        		 here it checks 9>8--true
            	 max=sum;// so 9 stores at max now max value is 9 again loop iterate
            	 
//            	 here it checks 6>9--false
//            	 iteration ends here so max is 9 it will print 9
             }
         }
         
        
         
         System.out.println("maxium is:- "+max);
		
	}

}
