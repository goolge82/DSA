package com.gut;

public class Frequency2 {

	public static void main(String[] args) {
		
		
		String name="banana";
		
		boolean[] n=new boolean[name.length()];
		
		for(int i=0; i<name.length(); i++) {
			
			int count=1;
			if(n[i]) {
				continue;
			}
			
			for(int j=i+1; j<name.length(); j++) {
				if(name.charAt(i)==name.charAt(j)) {
					count++;
					n[j]=true;
				}
			}
			System.out.println(name.charAt(i)+"\t"+count);
		}

	}

}
