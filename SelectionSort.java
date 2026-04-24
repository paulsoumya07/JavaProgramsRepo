import java.util.Scanner;
public class SelectionSort {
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
         //performing selecton sort
        int min, temp;
        for(int i=0; i<len; i++)
        {
            min = i;
            for(int j=i+1; j<len; j++)
            {
                if(arr[j] < arr[min])
                {
                    min = j;
                }
                temp = arr[i];
                arr[i] = arr[min];
                arr[min] = temp;
            }
        }
        System.out.println("After Selection sort: ");
        for(int i = 0; i<len; i++)
        {
            System.out.println(arr[i]+" ");
        }
    }
}
