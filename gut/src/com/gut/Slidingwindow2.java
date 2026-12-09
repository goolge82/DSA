package com.gut;

public class Slidingwindow2 {

	public static void main(String[] args) {
		
		
//
//		1. Find all occurrences of a pattern in a text.
//		Example:
//		Input:
//		text = "AABAACAADAABAABA"
//		pattern = "AABA"
//		Output:
//		[0,9,12]
		
		String text="AABAACAADAABAABA";
		
		String pattern="AABA";
		
		occurence(text,pattern);
		
	}
	
	public static void occurence(String text, String pattern) {
		
		
		int p=pattern.length();
		
		String window="";
		
		int left=0;
		int right=0;
		
		for(right=0; right<text.length(); right++) {
			
			window+=text.charAt(right);
			
			if(right-left+1==p) {
				if(window.equals(pattern)) {
					System.out.print(left+" ");
				}
				
				window=window.substring(1);
				left++;
			}
		}
	}

}
