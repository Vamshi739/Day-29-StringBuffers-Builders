package com.codegnan.stringexamples;

import java.util.Scanner;

public class ReplaceString {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String base = scanner.nextLine();
		int start = scanner.nextInt();
		int end = scanner.nextInt();
		scanner.nextLine();
		String replacement = scanner.nextLine();
	    
		StringBuffer s= new StringBuffer(base);
		s.replace(start,end,replacement);
		System.out.println(s.toString());
		
		

	}

}
