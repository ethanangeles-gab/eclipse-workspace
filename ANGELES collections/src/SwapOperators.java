
public class SwapOperators {
	public static void main(String[] args) {
		int a=25, b=50;
		
		System.out.println("Initial Value");
		System.out.println("a =  " +a);
		System.out.println("b =  " +b);
		
		int temp=a;
		a=b;
		b=temp;
		
		System.out.println("Final Value");
		System.out.println("a =  " +a);
		System.out.println("b =  " +b);
	}

}