package com.gut;

public class Anagram1 {

	public static void main(String[] args) {
		
		
		
		
		String str1="listen";
		String str2="silent";
		
		System.out.println(isAnagram(str1, str2));
		
	}
		
		public static boolean isAnagram(String str1, String str2) {
			
			int[] freq=new int[256];
			
		if(str1.length()!=str2.length()) {
			return false;
		}
		
		for(int i=0; i<str1.length(); i++) {
			
			char c=str1.charAt(i);
			freq[c]++;
			
			char c1=str2.charAt(i);
			freq[c1]--;
			
		}
		
		for(int i=0; i<freq.length; i++) {
			if(freq[i]!=0) {
				return false;
			}
			
		}
		return true;
		
		}


}
