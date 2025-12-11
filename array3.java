
/**
 * Write a description of class array3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class array3{

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};
        double sum=0;

        for (int i=0; i<arr.length;i++ ) {
            sum+=arr[i];   
        }

        double average = sum/arr.length;
        System.out.println("Average of the array elements: " + average);
    }

}