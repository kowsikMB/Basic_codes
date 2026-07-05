
public class Large_Num {
public static void main(String[] args) {
	int [] arr= {12,13,45,68,95};
	int max=arr[0];    //6
	for(int i=0;i<arr.length;i++) {//if use length-1 and <= also
		if(arr[i]>max) {  //largest using> and smallest using<
			max=arr[i];
		}
	}
	System.out.println("largest value : "+ max);
}
}
