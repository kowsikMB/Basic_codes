
public class Palindrome {
public static void main(String [] args) {
	String pal="mam";
	String low=pal.toLowerCase();
	String rev="";
	for(int i=pal.length()-1;i>=0;i--) {
		rev=rev+low.charAt(i);
	}
	if(low.equals(rev)) {
		System.out.println("Palindrome  "+ rev);
	}
	else {
		System.out.println("Not Palindrome "+rev);
	}
}
}
