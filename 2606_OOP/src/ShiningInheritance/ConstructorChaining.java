package ShiningInheritance;
class A {
    A() {
        super();
        System.out.println("A");
    }
}
class B extends A {
   B() {
       super();
       System.out.println("B");
    }
}
class C extends B {
    C() {
        super();
        System.out.println("C");
    }
}

public class ConstructorChaining {
    public static void main(String[] args) {
        C obj = new C();
    }
}