package com.gut;

public class Merge {
	
//	first i create a class megre
//	in merge class i pass some parameters
	public void megre(int[] arr, int start, int end) {
		
		if(start>=end) {
			return;
		}
		
//		first i did dividing an array into two halfs
//		so mid=(s+e)/2
		int mid=(start+end)/2;
		
//		then after dividing i am doing sorting for left side i mean start side
//		arr,start--->mid
		megre(arr,start, mid);
		
//		then after right side of arr at end side
//		arr, it need to move so mid+1--->end
		megre(arr, mid+1, end);
		
		
//		here i mergeing array, both starting to ending
		megre(arr, start, mid, end);
	}
	
	
	
//	now here to megre and sort both sides here i create class 
    public void megre(int[] arr, int start, int mid, int end) {
    	
    	
//    	i declared some varible to do operations
    	
    	
    	int[] temp = new int[end - start + 1];
    	
//    	leftside half
    	int left=start;
    	
//    	rightside half
    	int right=mid+1;
    	
    	
    	int k=0;
    	
    	
//    	left half
    	
//    	left arr[]={3,7,5,9,}
    	
    	while(left<=mid && right<=end) {
    		
    		if(arr[left]<=arr[right]) {
    			
    			temp[k]=arr[left];
    			left++;
    			k++;
    		}
    		else {
    			temp[k]=arr[right];
    			right++;
    			k++;
    		}
    	}
    	
    	while(left<=mid) {
    		temp[k]=arr[left];
			left++;
			k++;
    		
    	}
    	
    	while(right<=end) {
    		temp[k]=arr[right];
			right++;
			k++;
    		
    	}
    	
    	for(int i=0; i<temp.length; i++) {
    		arr[start+i]=temp[i];

    	}
		
	}

	

	public static void main(String[] args) {
		
		int[] arr= {3,7,5,9,2,6,12,4,8};
		
		Merge m=new Merge();
		
		 m.megre(arr, 0, arr.length - 1);
		
		for(int i=0; i<arr.length; i++) {
			
			System.out.print(arr[i]+",");
			
		}
		System.out.println();
		

	}

}
