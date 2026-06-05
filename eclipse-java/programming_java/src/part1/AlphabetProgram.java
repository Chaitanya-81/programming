package part1;

import java.util.Scanner;

public class AlphabetProgram {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num=sc.nextInt();
		char ch='A';
		for(int i=1;i<=num;i++) {
			for(int j=1;j<=num;j++) {
				System.out.print(ch + " ");
			}
			System.out.println();
			ch++;
		}
	}

}
