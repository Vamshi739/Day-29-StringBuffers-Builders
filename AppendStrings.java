package com.codegnan.stringexamples;

import java.util.Scanner;

public class AppendStrings {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        // Input two strings from user
	        String str1 = sc.nextLine();
	        String str2 = sc.nextLine();

	        // Use StringBuffer to append
	        StringBuffer s = new StringBuffer();
	        s.append(str1);
	        s.append(str2);

	        // Print combined string
	        System.out.println(s.toString());

	        sc.close();
	    }
	}

