package com.codegnan.stringexamples;

import java.util.Scanner;

public class Suffix {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String base = scanner.nextLine();
		int num = scanner.nextInt();
		scanner.nextLine();
		String suffix = scanner.nextLine();
		StringBuffer s= new StringBuffer();
		s.append(base+num+suffix);
		System.out.println(s.toString());
		
		
	}

}
