package part1;

import java.util.Scanner;

public class Patterns {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number: ");
		int num=9;
		for(int i=1;i<=num;i=i+1) {
			for(int j=1;j<=num;j=j+1) {
				if((i==1||j==1||i+j==num+1||i+j>=num+1)!=true) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}

}
