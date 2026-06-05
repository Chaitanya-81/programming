package recurssion;

public class Test {

	public static void main(String[] args) {
		int num=3;
		int i=1;
		print(i,num);
	}

	public static void print(int i, int num) {
		if(i>num) {
			return ;
		}
		System.out.println(i);
		print(++i,num);
		System.out.println(i);
		print(++i,num);
	}
}
