package part1;

import java.util.Scanner;

public class Abcde {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num=sc.nextInt();
		char ch='A';
		for(int i=1;i<=num;i++) {
			ch++;
			for(int j=1;j<=num-i+1;j++) {
				System.out.print(ch++ + " ");
			}
			System.out.println();
		}
	}

}
