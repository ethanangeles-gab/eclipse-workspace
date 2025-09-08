package ArrayInputSeats;
    import java.util.*;

    public class ArrayInput2D {

        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            System.out.println("Enter row: ");
            int row = input.nextInt();
            System.out.println("Enter column: ");
            int col = input.nextInt();

            ArrayDisplay2D obj = new ArrayDisplay2D();
            obj.display(row, col);

        }

    }
