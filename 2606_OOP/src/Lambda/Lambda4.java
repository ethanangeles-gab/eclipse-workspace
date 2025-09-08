package Lambda;

@FunctionalInterface
interface Greet {
    public String afterBirthday(String name, int age);
}

public class Lambda4{
    public static void main(String [] args){
        //Single statement
        Greet g1 = (name, age) -> {return name + ", after your birthday, you will be " + (age + 1) + " years old.";};
        Greet g2 = (name, age) -> {return "And, " + name + ", after your birthday, you will be " + (age + 1) + " years old.";};

                System.out.println(g1.afterBirthday("Chris", 30));
                System.out.println(g1.afterBirthday("Yeri", 24));


    }
}
