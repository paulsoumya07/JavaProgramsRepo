import java.util.Scanner;
public class BubbleSort {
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
        //now we will sort the array in Ascending order.(Bubble sort)
        int temp;
        for(int i=0; i<len; i++)
        {
            for(int j=i+1; j<len; j++)
            {
                if(arr[i] > arr[j])
                {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println("After sorting array is: ");
        for(int i = 0; i<len; i++)
        {
            System.out.println(arr[i]+" ");
        }
    }
    
}
