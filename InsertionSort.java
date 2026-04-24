import java.util.Scanner;
public class InsertionSort {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int size = sc.nextInt();
        int arr[] = new int[size];
        int len;
        len = arr.length;
        System.out.println("Input Array elements: ");
        for(int i=0; i<len; i++)
        {
            arr[i] = sc.nextInt();
        }
        System.out.println("print the elements of array: ");
        for(int i = 0; i<len; i++)
        {
            System.out.println(arr[i]+" ");
        }
        //performing insertion sort.
        int temp, j;
        for(int i=1; i<len; i++)
        {
            temp = arr[i];
            j=i;
            while(j>0 && arr[j-1]>temp)
            {
                arr[j] = arr[j-1];
                j = j-1;
            }
            arr[j] = temp;
        }
        System.out.println("After insertion sorting: ");
        for(int i = 0; i<len; i++)
        {
            System.out.println(arr[i]+" ");
        }
    }
    
}
