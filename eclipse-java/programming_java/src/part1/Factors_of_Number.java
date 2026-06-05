package part1;

import java.util.Scanner;

public class Factors_of_Number {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number: ");
		int n=sc.nextInt();
		if(n>0) {
			factors(n);
			factorsCount(n);
		}else {
			System.out.println("please enter number greater than '0' !!" );
		}
	}

	//factors
	public static void factors(int n) {
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				System.out.println(i);
			}
		}
	}
	
	//factors count
	
	public static void factorsCount(int n) {
		int count=0;
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				count++;
			}
		}
		System.out.println("count of factors for "+n+ " are: "+count);
	}
}
