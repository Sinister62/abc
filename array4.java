
/**
 * Write a description of class array4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class array4
{
    public static void main(String[] args)
    {
        //for 1D array
        int[] elements= {10,90,58,21,50};
        for(int i=0; i<5; i++){
            System.out.println(elements[i]);
        }
        // for 2D array
         Scanner sc = new Scanner(System.in);
         int[][] arr = new int[1][5];
          System.out.println("Enter 5 integers:");
        for (int i = 0; i < 5; i++) {
            arr[0][i] = sc.nextInt();
    System.out.println("\nElements in the 2D array:");
        for (int j= 0; j < 5; j++) {
            System.out.print(arr[0][j] + " ");
        }
        
    }
    
    
}
}