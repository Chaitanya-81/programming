package part1;

import java.util.Scanner;

public class Days_In_A_Month_Of_LeapYear {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a year: ");
		int year=sc.nextInt();
		System.out.println("enetr any month: ");
		int month=sc.nextInt();
		switch(month) 
		{
			case 1,3,5,7,8,10,12:
			{
				System.out.println("31- Days.");
				break;
			}
			case 4,6,9,11:
			{
				System.out.println("30-Days.");
				break;
			}
			case 2:
			{
				if((year%400==0)||(year%4==0 && year%100!=0))
				{
					System.out.println("29-Days.");
				}
				else{
					System.out.println("28-Days.");
				}
				break;
			}
			default:{
				System.out.println("Invalid Month!!");
			}
		}
	}

}
