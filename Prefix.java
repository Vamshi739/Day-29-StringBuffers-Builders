package com.codegnan.stringexamples;

import java.util.Scanner;

public class Prefix {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String base = scanner.nextLine();
		String prefix = scanner.nextLine();
		StringBuffer s=new StringBuffer();
		s.append(prefix+base);
		System.out.println(s.toString());
	}

}
