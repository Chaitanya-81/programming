package part1;
import java.util.Scanner;
public class DecimalToBinary {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the decima value: ");
		int dec=sc.nextInt();
		int bin=0,i=1;
		while(dec!=0) {
			int rem=dec%2;
			bin=bin+(rem*i);
			dec=dec/2;
			i=i*10;
		}
		System.out.println("Binary:" + bin);
	}

}
