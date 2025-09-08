package Array_Objects_Review;

public class SampleArray {
    public static void main(String[] args){
        int arr1[] = new int[5];
        for (int e : arr1) {
            System.out.println(e);
        }

        double arr2[] = new double[5];
        for (double e : arr2) {
            System.out.println(e);
        }

        boolean arr3[] = new boolean[5];
        for (boolean e : arr3) {
            System.out.println(e);
        }

        String arr4[] = new String[5];
        for (int ctr = 0; ctr < arr4.length; ctr++) {
            System.out.println(arr4[ctr]);
        }
        System.out.println(arr4.length);
    }
}
