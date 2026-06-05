package part1;

import java.util.Scanner;

public class FactorialOfNumber {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		int fact=1;
		while(num!=0) {
			fact=fact*num;
			num=num-1;
		}
		System.out.println(fact);
	}

}
