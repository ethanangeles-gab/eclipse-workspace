package Array_Objects_Review;

public class JaggedArray {
    public static void main(String[] args) {
        int irreg[][] = new int[4][];
        irreg[0] = new int[4];
        irreg[1] = new int[2];
        irreg[2] = new int[3];
        irreg[3] = new int[1];

        for (int r = 0; r < irreg.length; r++) {
            for (int c = 0; c < irreg[r].length; c++) {
                System.out.print(irreg[r][c] + "\t");
            }
            System.out.println();
        }

        Object heterogenous[][] = new Object[4][];
        heterogenous[0] = new Integer[4];
        heterogenous[1] = new Double[2];
        heterogenous[2] = new Boolean[3];
        heterogenous[3] = new String[1]; // Resize the array to accommodate more elements

        ((Integer[]) heterogenous[0])[0] = 5;
        ((Integer[]) heterogenous[0])[1] = 10;
        ((Integer[]) heterogenous[0])[2] = 15;
        ((Integer[]) heterogenous[0])[3] = 20;
        ((Double[]) heterogenous[1])[0] = 5.25;
        ((Double[]) heterogenous[1])[1] = 10.5;
        ((Boolean[]) heterogenous[2])[0] = true;
        ((Boolean[]) heterogenous[2])[1] = false;
        ((Boolean[]) heterogenous[2])[2] = true;
        ((String[]) heterogenous[3])[0] = "Ethan";

        for (int r = 0; r < heterogenous.length; r++) {
            for (int c = 0; c < heterogenous[r].length; c++) {
                System.out.print(heterogenous[r][c] + "\t");
            }
            System.out.println();
        }
    }
}