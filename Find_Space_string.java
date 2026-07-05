
public class Find_Space_string {

	public static void main(String[] args) {
		String str="hello java helle";
		char sp=' ';
		int t=1; int j=0;
		for(int i=0;i<=str.length()-1;i++) {
			if(str.charAt(i)==(sp)) {
				t++;
				j++;
			}
			
		}
			System.out.println("Word : "+ t);
			System.out.println("Space : "+ j);
			
		}

	}


