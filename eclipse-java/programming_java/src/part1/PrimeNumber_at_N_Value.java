package part1;

import java.util.Scanner;

public class PrimeNumber_at_N_Value {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the value for the prime number you want: ");
		int N=sc.nextInt();
		System.out.println( N+ "th Prime number is: "+ n_th_PrimeValue(N));
	}
	
	public static int n_th_PrimeValue(int n) {
		int num=2,primecount=0;
		while(primecount!=n) {
			int count=0;
			for(int i=1;i<=num;i++) {
				if(num%i==0) {
					count++;
				}
			}
			if(count==2) {
				primecount++;
			}
			num++;
		}
		return num-1;
	}

}
