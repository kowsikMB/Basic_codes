
public class Large_Second_num {

	public static void main(String[] args) {
		int [] arr= {12,551,20,15,16,18,19};
		int fir=arr[0];
		int sec=0;
		for(int i=0;i<=arr.length-1;i++) {
			if(arr[i]>fir) {
				sec=fir;
				fir=arr[i];
							}              
		
		else if (arr[i]>sec) {
			sec=arr[i];
		}
		}
		System.out.println("first "+fir);
		    System.out.println("Second "+sec);

	}

}
