
public class Array_Average {

	public static void main(String[] args) {
		int[] arr= {21,23,34,60,10};
		int sum=0;
		double avg=0;
		for(int i=0;i<=arr.length-1;i++) {
			sum+=arr[i];
		}
		
		avg=(double)sum/arr.length;
		System.out.println(avg);

	}

}
