import java.util.*;
public class code1 { 
     

    public static void main(String[] args) {
         

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of matrix");
        int size = sc.nextInt();
        int arr[][] = new int[size][size];
        System.out.println("Enter the content of matrx");
        for(int i = 0 ; i<arr.length; i++){
            for(int j = 0 ; j<arr[0].length; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("the numbers are");
        for(int i = 0 ; i<arr.length; i++ ){
            for(int j = 0; j<arr[0].length; j++){
                System.out.println(arr[i][j] +"");
            }
            System.out.println();
        }

    }
}
