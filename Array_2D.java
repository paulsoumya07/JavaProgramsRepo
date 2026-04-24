import java.util.*;
public class Array_2D {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The number of rows: ");
        int n = sc.nextInt();
        System.out.println("Enter The number of coloumns: ");
        int m = sc.nextInt();
        int arr[][] = new int[n][m];

        System.out.println("Input Elements in array: ");
        for(int i=0; i<n; i++)
        {
            for(int j=0; j<arr[i].length; j++)
            {
                arr[i][j] = sc.nextInt();
            }
            System.out.println();
        }
        
        System.out.println("Print Elements in array: ");
        for(int i=0; i<n; i++)
        {
            for(int j=0; j<arr[i].length; j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        
        System.out.println("Print The diagonals- ");
        for(int i=0; i<arr.length; i++)
        {
            for(int j=0; j<arr[i].length; j++)
            {
                if( i == j)
                {
                    System.out.println(arr[i][j]);
                }
            }
        }

         System.out.println("Print The diagonals- ");
        for(int i=0; i<arr.length; i++)
        {
            for(int j=0; j<arr[i].length; j++)
            {
                if((i + j) == arr[i].length - 1 )
                {
                    System.out.println(arr[i][j]);
                }
            }
        }
        
        sc.close();
    }
}
