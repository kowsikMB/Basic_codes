
public class Count_Specific {

	public static void main(String[] args) {
	int [] arr= {10, 5, 10, 20, 10, 30, 40};
	int count=0;
	for(int i=0;i<=arr.length-1;i++) {
		if(10==arr[i]) {
			count++;
		}
	}
	System.out.println("10 Appear "+count+" Times");
	
	}
	

}
