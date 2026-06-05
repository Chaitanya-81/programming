package part1;
public class Fibinocci {
	public static void main(String[] args) {
		int N=10;
		fibinocciSeries(N);
	}
	public static void fibinocciSeries(int N) {
		int m=0,n=1,count=1;
		System.out.print(m + " ");
		while(count<N) {
			int temp=m+n;
			m=n;n=temp;
			count++;
			System.out.print(m + " ");
		}
		System.out.print(n);
	}
}