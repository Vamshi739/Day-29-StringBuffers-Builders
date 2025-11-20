package com.codegnan.stringexamples;

import java.util.Scanner;

public class InsertString {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String base = scanner.nextLine();
		int index = scanner.nextInt();
		scanner.nextLine();
		String insert = scanner.nextLine();
		StringBuffer s = new StringBuffer(base);
		s.insert(index,insert);
		System.out.println(s.toString());

	}

}
