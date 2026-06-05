package part1;

import java.util.Scanner;

public class TablesWithinRange {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the smaller limit");
		int a=sc.nextInt();
		System.out.println("enter the higher limit");
		int b=sc.nextInt();
		rangeTables(a,b);
	}
	
	//tables within range
	
	public static void rangeTables(int m, int n) {
		for(int i=m;i<=n;i++) {
			for(int j=1;j<=10;j++) {
				System.out.println(m+" * "+j+" = "+(m*j));
			}
			System.out.println("---------------------");
			m++;
		}
	}
}
