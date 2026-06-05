package part1;

import java.util.Scanner;

public class ArmstrongNumber {
	public static void main(String [] args)
	{
		int count=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number:");
		int number=sc.nextInt();
		int temp=number;
		while(number!=0) 
		{
			number=number/10;
			count++;
		}
		number=temp;
		int sum=0;
		while(number!=0) 
		{
			int base=number%10;
			int power=1;
			for(int i=1;i<=count;i++) 
			{
				power=power*base;
			}
			sum =sum+power;
			number=number/10;
		}
		if(temp==sum) 
		{
			System.out.println(temp+" is Armstrong.");
		}
		else 
		{
			System.out.println(temp+"is not Armstrong.");
		}
	}
}
