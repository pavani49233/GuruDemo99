package basicprograms;

public class primenot {
	public static void main(String[] args) {
	
		int x=100;
		int count=0;
		for(int i=1;i<=x;i++) {
			  if (x % i == 0) {
	                count++;
	            }
			}
		
		if(count==2) {
			System.out.println("prime");
		}
		else {
			System.out.println("not");
		}
}
}


