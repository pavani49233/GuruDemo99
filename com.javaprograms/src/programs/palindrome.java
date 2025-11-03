package programs;

public class palindrome {
 public static void main(String[] args) {
	

	int num=121;
	int palindrome=num;
	int reverse=0;
	while(palindrome!=0) {
		int digit=palindrome%10;
		reverse=reverse*10+digit;
		palindrome=palindrome/10;
	}

     if (num == reverse) {  
         System.out.println(num + " is a palindrome");
     } else {
         System.out.println(num + " is not a palindrome");
     }
 }
}




