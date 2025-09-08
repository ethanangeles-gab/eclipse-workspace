package TestSNS;

public class TestStaticNonStatic {
    public static void main(String[] args) {
        SampleStaticNonStatic s = new SampleStaticNonStatic();
        s.greetHi("Chris");

        SampleStaticNonStatic.greetHello("Topher");

        SampleStaticNonStatic s1 = new SampleStaticNonStatic();
        s.greetHello("Chris");

        SampleStaticNonStatic n1 = new SampleStaticNonStatic();
        SampleStaticNonStatic n2 = new SampleStaticNonStatic();
        System.out.println(n1.num1);
        System.out.println(n2.num1);
        System.out.println("================");


        n1.num1 = n1.num1 + 5;
        System.out.println(n1.num1);
        n2.num1 = n2.num1 + 5;
        System.out.println(n2.num1);

    }

}