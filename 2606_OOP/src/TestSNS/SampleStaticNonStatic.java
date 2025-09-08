package TestSNS;

    public class SampleStaticNonStatic {
        public void greetHi(String name) {
            System.out.println("Hi, " + name + "!");
        }
        public static void greetHello(String name){
            System.out.println("Hello, " + name +"!");

        }

        public static int num1 = 10;
        public int num2 = 20;
    }

