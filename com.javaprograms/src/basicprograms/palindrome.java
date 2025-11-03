package basicprograms;

public class palindrome {
	public static void main(String[] args) {
		int num=423;
		int palindrome=num;
		int reverse=0;
		 while(palindrome!=0) {
			 int digit=palindrome%10;
			 reverse	=reverse*10+digit;
			palindrome=palindrome/10;
		 }
		 if(palindrome==num) {
			 System.out.println("palin");
		 }
		 else {
			 System.out.println("noy");
		 }
	}

}
