package programs;

public class fibnacciserires {
	public static void main(String[] args) {
		int num1=0;
		int num2=1;
		int num3=0;
		System.out.println(num1+" ");
		for(int i=0;i<10;i++) {
			num3=num2+num1;
			System.out.println(num3+" ");
		num1=num2;
		num2=num3;
}

}
}
