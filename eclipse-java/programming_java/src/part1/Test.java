package part1;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		//Area and perimeter of circle
		System.out.println("enter radis of circle: ");
		double radius=sc.nextDouble();
		double area=((22/7)*(radius*radius));
		double perimeter=2*(22/7)*radius;
		System.out.println("area of circle is: "+area+ "\nPerimeter of circle : "+perimeter);
		
		
		//area and perimeter of rectangle
		System.out.println("enter length of rectangle:");
		double l=sc.nextDouble();
		System.out.println("enter breadth of rectangle: ");
		double b=sc.nextDouble();
		System.out.println("area of rectangle is: "+l*b);
		System.out.println("peerimeter of rectangle: "+ (2*l*b));
		
		//square
		System.out.println("enter a side value of square: ");
		double x=sc.nextDouble();
		System.out.println("perimeter: "+4*x);
		System.out.println("area: "+ x*x);
		
		//triangle
		
		System.out.println("enter the length of traingle: ");
		double base=sc.nextDouble();
		System.out.println("enter the second side of traingle: ");
		double d=sc.nextDouble();
		System.out.println("enter the third side of traingle: ");
		double c=sc.nextDouble();
		System.out.println("enter the height of traingle: ");
		double height=sc.nextDouble();
	    double perimetertriangle= base+d+c;
	    double areatriangle=(1/2)*base*height;
		System.out.println("area of traingle: "+ areatriangle +"\n perimeter of triangle: "+ perimetertriangle);
	}

}
