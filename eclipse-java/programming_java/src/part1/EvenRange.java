package part1;
import java.util.Scanner;
public class EvenRange {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("eneter starting value");
		int a=sc.nextInt();
		System.out.println("eneter ending value");
		int b=sc.nextInt();
		evenMtoN(a,b);
		System.out.println("----------------------------");
		oddMtoN(a,b);
		System.out.println("----------------------------");
		sumOfN(b);
		System.out.println("----------------------------");
		productOfN(b);
		System.out.println("----------------------------");
		sumRangeOfEven(a,b);
		System.out.println("----------------------------");
		sumRangeOfOdd(a,b);
		System.out.println("----------------------------");
		firstNEvenNumbers(b);
		System.out.println("----------------------------");
		tables(b);
	}
	public static void evenMtoN(int M, int N) {
		System.out.println("even numbers: ");
		for(int i=M;i<=N;i++) {
			if(i%2==0) {
				System.out.println(i);
			}
		}
	}
	
	//odd values method
	public static void oddMtoN(int M , int N) {
		System.out.println("odd numbers: ");
		for(int i=M;i<=N;i++) {
			if(i%2!=0) {
				System.out.println(i);
			}
		}
	}
	
	//sum of N
	public static void sumOfN(int N) {
		int sum = 0;
		System.out.print("sum of N numbers from 1:");
		for(int i=1;i<=N;i++) {
			sum=sum+i;
		}
		System.out.println(sum);
	}
	//product
	
	public static void productOfN(int N) {
		int product =1;
		System.out.println("product of N numbers is: ");
		for(int i=1;i<=N;i++) {
			product*=i;
		}
		System.out.println(product);
	}
	//sum of even numbers in range
	public static void sumRangeOfEven(int m , int n) {
		System.out.println("sum of even numbers in range:");
		int sum=0;
		for(int i=m;i<=n;i++) {
			if(i%2==0) {
				sum+=i;
			}
		}
		System.out.println(sum);
	}
	
	//sum of odd numbers in range
	public static void sumRangeOfOdd(int m , int n) {
		System.out.println("sum of odd numbers in range:");
		int sum=0;
		for(int i=m;i<=n;i++) {
			if(i%2!=0) {
				sum+=i;
			}
		}
		System.out.println(sum);
	}
	
	// print first 10 even numbers
	public static void firstNEvenNumbers(int N) {
		System.out.println("n even numbers from 1:");
		for(int i=0;i<2*N;i+=2) {
			if(i%2==0) {
				System.out.println(i);
			}
		}
	}
	
	//print Multiplication table of given number
	public static void tables(int n) {
		System.out.println(n+ " table: ");
		for(int i=1;i<=10;i++) {
			System.out.println(n+"*"+i+"="+(n*i));
		}
	}
}