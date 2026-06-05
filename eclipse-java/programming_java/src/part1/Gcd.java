package part1;

public class Gcd {

	public static void main(String[] args) {
		int a=12;
		int b=18;
		System.out.println(greatestCommonDivisor(a, b));
	}
	//gcd
	public static int greatestCommonDivisor(int num1,int num2) {
		int res=1;
		if((num1!=num2) && num1>0 &&num2 > 0) {
			for(int i=2;i<=num1 && i<=num2;i++) {
				if((num1%i==0) && (num2%i==0)) {
					res=i;
				}
			}
		}
		return res;
	}
	
	//wajp to print square root
	public static void squareRoot(int num1) {
		
	}

}