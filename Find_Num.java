
public class Find_Num {

	public static void main(String[] args) {
		boolean ischeck = false;
		    int [] arr= {10, 15, 20, 25, 30, 35};  //5<6  5<=5
		    for(int i=0;i<=arr.length-1;i++) {
		    	 if(25==arr[i] ){
		    		 ischeck=true;
		    	 }
		    }
		    if (ischeck) {
		    	System.out.println("25 Found");
		    }
		    else {
		    	System.out.println("25 is not Found ");
		    }
	}

}
