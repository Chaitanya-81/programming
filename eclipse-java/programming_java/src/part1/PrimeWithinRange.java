package part1;

import java.util.Scanner;

public class PrimeWithinRange {
	static int primecount;
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter value of a such that a is greather than 1: ");
		int a=sc.nextInt();
		System.out.println("enter value of b such that b is greater than "+a + " : ");
		int b=sc.nextInt();
		System.out.println("count of prime within range are: "+ countofPrimeNumberswithinRange(a,b));
	}
	
	public static int countofPrimeNumberswithinRange(int m,int n) {
		if(m>1 && n>m) {
			for(int i=m;i<=n;i++) {
				int count=0;
				for(int j=1;j<=i;j++) {
					if(i%j==0) {
						count++;
					}
				}
				if(count==2) {
					primecount++;
				}
			}
		}else {
			System.out.println("error");
		}
		return primecount;
	}
}
