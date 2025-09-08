package Array_Objects_Review;

public class ArrayCopy {
    public static void main(String[] args) {
        int[] source = {1,2,3,4,5};
        int[] dest = {10,9,8,7,6,5,4,3,2,1};

        System.out.println("source");
        for (int e : source)
            System.out.println(e + "\t");

        System.out.println("\ndest");
        for (int e : dest)
            System.out.println(e + "\t");

        System.arraycopy(source,0,dest,0,source.length);
        System.out.println("\nnew dest");
        for (int e : dest)
            System.out.println(e + "\t");

    }
}
