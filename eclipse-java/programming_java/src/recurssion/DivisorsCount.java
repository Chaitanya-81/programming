package recurssion;
public class DivisorsCount {
	static int count=0;
	public static void main(String[] args) {
		int num=10,i=1;
		divisor(num, i); 
		System.out.println(count);
		if(count==2) System.out.println("prime");
		else System.out.println("not prime");
		//System.out.println(primeNo(count));
	}
	public static void divisor(int num, int i) {
		if(i>num) return ;
		else if(num%i==0) {
			count++;
			divisor(num,++i);
			return ;
		}
		else {
			divisor(num,++i);
			return ;
		}
	}
	/*public static String primeNo(int count) {
		if(count==2) return "Prime Number";
		else return "not prime number";
	}*/
}