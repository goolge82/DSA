package com.gut;

import java.util.Scanner;

public class Linear {

	public static void main(String[] args) {
		
		
		int[] arr= {10,20,30,40,50};
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter index value to find :- ");
		
			int x=sc.nextInt();
		
		
		boolean found=false;
		for(int i=0; i<arr.length; i++) {
			
			if(x==arr[i]) {	
			found=true;
			System.out.println(i);
			break;
				
			}
			
		}
		if(!found) {
			System.out.println("give number index not found");
		}
		
		sc.close();
	}

}
