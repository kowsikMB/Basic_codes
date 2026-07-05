
public class Vowels {
public static void main(String[] args) {
	String str="education";
	String small=str.toLowerCase();
	int count=0;

for(int i=0;i<str.length();i++) {
		if(small.charAt(i) == 'a' ||
	               small.charAt(i) == 'e' ||
	               small.charAt(i) == 'i' ||
	               small.charAt(i) == 'o' ||
	               small.charAt(i) == 'u') {
			count++;
		}
		}
		System.out.println("Number of Vowels : "+ count);
	}
}

