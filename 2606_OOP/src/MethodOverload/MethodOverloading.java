package MethodOverload;

public class MethodOverloading {
    public static void main(String[] args) {

        add(5, 10);
        add(5.5, 10);
        add(5.5, 10.5);
        add(5, 10, 20);
        add(5, 10, 20, 50.5);
    }
    public static void add(int n1, int n2) {
        System.out.println(n1 + n2);

    }

   public static void add(double n1, int n2) {
        System.out.println(n1 + n2);

    }

    public static void add(double n1, double n2) {
        System.out.println(n1 + n2);

    }

    public static void add(double n1, double n2, double n3) {
        System.out.println(n1 + n2 + n3);

    }

        public static void add(double... n){
            double sum = 0;
            for (double i : n) {
                sum += i;
            }
            System.out.println(sum);
        }
    }

