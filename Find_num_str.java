
public class Find_num_str {
public static void main(String [] args) {
	 String str="jeav13progr33m";
	 int count=0;
	 int j=0;
	 for(int i=0;i<=str.length()-1;i++) {
		 if(Character.isLetter(str.charAt(i))) {  // if i=0  (character.isdigit(j))-->
			 count++;
		 }
		 else {
			 j++;
		 }
		 
				 }
	 System.out.println("count Alphabet : "+ count );
	 System.out.println("count Digit : "+ j );
}
}
 