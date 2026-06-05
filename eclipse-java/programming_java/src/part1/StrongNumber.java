package part1;

import java.util.Scanner;

public class StrongNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int sum=0;
		System.out.println("enetr any number: ");
		int num=sc.nextInt();
		int temp=num;
		while(num!=0) {
			int fact=1;
			int rem=num%10;
			while(rem!=0) {
				fact=fact*rem;
				rem=rem-1;
			}
			num=num/10;
			sum=sum+fact;
		}
		if(temp==sum) {
			System.out.println(temp + " is a Strong number" );
		}else {
			System.out.println(" is not a strong number.");
		}
	}

}
