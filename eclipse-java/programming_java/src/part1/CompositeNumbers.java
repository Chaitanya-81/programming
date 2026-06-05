package part1;

public class CompositeNumbers {
	static int sum;
	public static void main(String[] args) {
		int a=4,b=6;
		System.out.println(sumofCompositeNumbersWithInRange(a,b));
	}
	public static int sumofCompositeNumbersWithInRange(int m, int n) {
		if(m>1 && n>m) {
			for(int i=m;i<=n;i++) {
				int count=0;
				for(int j=1;j<=i;j++) {
					if(i%j==0) {
						count++;
					}
				}
				if(count>2) {
					sum+=i;
				}
			}
		}else {
			System.out.println("enter a number greater than 1 for m and a number greater than m for n: ");
		}
		
		return sum;
	}

}
