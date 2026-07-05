
public class Array_Even {

	public static void main(String[] args) {
		int [] arr= {12,13,45,68,2};
		int count=0;
		int odd=0;
		for(int i=0;i<=arr.length-1;i++) {
			if(arr[i]%2==0) {
				count++;
			}
			else {
			odd++;
			}
		}
		System.out.println("Even: "+count);
		System.out.println("Odd : "+odd);

	}

}
