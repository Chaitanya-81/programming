package part1;

public class LargestNumber {
	public static void main(String[] args) {
		int arr[]= {20,30,2,15,33};
		if(arr.length<1) {
			System.out.println("-1");
		}else {
			int max=arr[0];
			int max2=max;
			for(int i=0;i<arr.length;i++) {
				if(arr[i]>max) {
					max2=max;
					max=arr[i];
				}
			}
			System.out.println(max);
			System.out.println(max2);
		}
	}
}