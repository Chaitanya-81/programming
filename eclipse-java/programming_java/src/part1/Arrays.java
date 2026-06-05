package part1;

import java.util.Scanner;

public class Arrays {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		//int size= sc.nextInt();
		String s[]=new String[5];
		for(int i=0;i<s.length;i++) {
			System.out.print("enter the String value for "+i+ " index:");
			s[i]=sc.next();
		}
		for(int i=0;i<s.length;i++){
			System.out.println(s[i]);
		}
	}
}
