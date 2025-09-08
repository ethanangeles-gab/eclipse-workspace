package testICS2602;
public class JavaOperators {
	public static void main(String[] args) {
		int x=0, y=0,z=0; int a=1, b=3, c=4;
		x = ++a-c*b+--b % 2;
		System.out.println("a="+a+"\tb="+b+"\tc="+c+"\tx="+x+"\ty="+y+"\tz="+z);
		y = x--+b*c-- ;
		System.out.println("a="+a+"\tb="+b+"\tc="+c+"\tx="+x+"\ty="+y+"\tz="+z);
		z += x*y++-a*c--;
		System.out.println("a="+a+"\tb="+b+"\tc="+c+"\tx="+x+"\ty="+y+"\tz="+z);
	}

}
