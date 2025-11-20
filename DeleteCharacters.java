package com.codegnan.stringexamples;

import java.util.Scanner;

public class DeleteCharacters {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String base = scanner.nextLine();
		int start = scanner.nextInt();
		int end = scanner.nextInt();
		StringBuilder s= new StringBuilder(base);
		s.delete(start, end);
		System.out.println(s.toString());
		scanner.close();

	}

}
