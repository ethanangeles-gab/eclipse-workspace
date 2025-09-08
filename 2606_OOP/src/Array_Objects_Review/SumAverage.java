package Array_Objects_Review;

public class SumAverage {
    public static void main(String[]args) {
        int sum=0;

        int [] quiz = {100,95,80,75,50};

        for (int e : quiz)
            sum += e;

        System.err.println("Sum: " + sum);
        System.out.println("Average: " + sum/quiz.length);

    }
}
