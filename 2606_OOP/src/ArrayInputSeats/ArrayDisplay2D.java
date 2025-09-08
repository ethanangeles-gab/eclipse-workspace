package ArrayInputSeats;

public class ArrayDisplay2D {

        void display(int row, int col) {
            char[][] arr2d = new char[10][4];
            int i, j;

            //array fill
            for (i=0; i<10; i++) {
                for(j=0; j<4; j++) {
                    if(i+1==row && j+1==col)
                        arr2d[i][j]='X';
                    else
                        arr2d[i][j]='*';
                }
            }

            //display
            System.out.println("\tCol1\tCo2\tCol3\tCol4");
            for(i=0; i<10; i++) {
                System.out.print("Row"+(i+1)+":|\t");
                for(j=0; j<4; j++)
                    System.out.print(arr2d[i][j]+"\t");
                System.out.println();
            }
        }
    }
