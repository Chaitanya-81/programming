package part1;

public class Swaping {

	public static void main(String[] args) {
		int a=10;
		int b=20;
		//without third variable
		{
			a=a+b;//30
			b=a-b;//10
			a=a-b;//20
			System.out.println(a);
			System.out.println(b);
		}
		
		
		//with third variable
		
		{
			int temp=b;
			b=a;
			a=temp;
			System.out.println(a);
			System.out.println(b);
		}
		
		// swap without addition and substraction
		
		{
			a=a*b;//200
			b=a/b;//10
			a=a/b;//20
			System.out.println(a);
			System.out.println(b);
			
		}
	}

}
