package part1;

import java.util.Scanner;

public class UpperCaseAlphabet {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		//whether the given character is uppercase or not
		System.out.println("enter any alphabet: ");
		char ch=sc.next().charAt(0);
		if(ch>='A'&& ch<='Z') {
			System.out.println("It is uppercase alphabet");
		}else {
			System.out.println("not an uppercase");
		}
		
	}

}
