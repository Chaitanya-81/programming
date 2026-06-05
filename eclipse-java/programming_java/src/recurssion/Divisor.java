package recurssion;

public class Divisor {

	public static void main(String[] args) {
		int num=20,i=1;
		divisor(num, i); 
	}

	public static void divisor(int num, int i) {
		if(i>num) return ;
		else if(num%i==0) {
			System.out.println(i);
			divisor(num,++i);
			return ;
		}
		else {
			divisor(num,++i);
			return ;
		}
	}

}
