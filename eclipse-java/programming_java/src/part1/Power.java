package part1;

import java.util.Scanner;

public class Power {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the base value: ");
		int base=sc.nextInt();
		System.out.println("enter the power value: ");
		int power=sc.nextInt();
		System.out.println(power(base,power));
	}
	
	public static int power(int base, int power){
		int sol=1;
		while(power!=0) {
			sol=sol*base;
			power--;
		}
		return sol;
	}

}
