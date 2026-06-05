package part1;
import java.util.Scanner;
public class BinaryToDecimal {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the binary(in 0's and 1's only) value: ");
		int bin=sc.nextInt();
		int dec=0,i=1;
		while(bin!=0) {
			int rem=bin%10;
			dec=dec+ (rem*i);
			bin=bin/10;
			i=i*2;
		}
		System.out.println("Decimal: " + dec);
	}

}
