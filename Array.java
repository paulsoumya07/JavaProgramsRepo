/* copy elements from array*/
/* import java.util.Scanner;
public class Array{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The size of array: ");
        int size = sc.nextInt();
        int arr1[] = new int[size];
        int arr2[] = new int[arr1.length];
        System.out.println("Input The elements in array: ");
        for(int i = 0; i<arr1.length; i++)
        {
            arr1[i] = sc.nextInt();
        }
        System.out.println("Print the elements of original Array: ");
        for(int i = 0; i<arr1.length; i++)
        {
            System.out.println(arr1[i]);
        }
        for(int i = 0; i<arr1.length; i++)
        {
            arr2[i] = arr1[i];
        }
        System.out.println("After coping elements of new array: ");
        for(int i = 0; i<arr2.length; i++)
        {
            System.out.println(arr2[i]);
        }
    }
} */

//add array elements.
/* import java.util.Scanner;
public class Array{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter THe size of the array: ");
        int size = sc.nextInt();
        int arr[] = new int[size];
        int len;
        len = arr.length;//length of the array.
        int sum = 0;
        System.out.println("Input Array elements: ");
        for(int i=0; i<len; i++)
        {
            arr[i] = sc.nextInt();
        }
        System.out.println("print the elements of array: ");
        for(int i = 0; i<len; i++)
        {
            System.out.println(arr[i]);
        }
        for(int i = 0; i<len; i++)
        {
            sum = sum + arr[i];
        }
        System.out.println("result is: "+sum);
    }

} */

//average of array.
/* import java.util.Scanner;
public class Array{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int size = sc.nextInt();
        int arr[] = new int[size];
        int len;
        len = arr.length;//length of the array.
        int sum = 0;
        int avg;
        System.out.println("Input Array elements: ");
        for(int i=0; i<len; i++)
        {
            arr[i] = sc.nextInt();
        }
        System.out.println("print the elements of array: ");
        for(int i = 0; i<len; i++)
        {
            System.out.println(arr[i]);
        }
        for(int i = 0; i<len; i++)
        {
            sum = sum + arr[i];
        }
        avg = sum/len;
        System.out.println("average is: "+avg);

    }
} */

// search an element.
/* import java.util.Scanner;
public class Array{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int size = sc.nextInt();
        int arr[] = new int[size];
        int len;
        len = arr.length;//length of the array.
        int search;
        System.out.println("Input Array elements: ");
        for(int i=0; i<len; i++)
        {
            arr[i] = sc.nextInt();
        }
        System.out.println("print the elements of array: ");
        for(int i = 0; i<len; i++)
        {
            System.out.println(arr[i]);
        }
        System.out.println("Enter the element you want to search: ");
        search = sc.nextInt();
        int count = 0;
        for(int i=0; i<len; i++)
        {
            if(search == arr[i])
            {
                count++;
                
            }
        }
        if(count > 0)
        {
            System.out.println("item found"+count+"times.");
        }
        else{
            System.out.println("item not found.");
        }
    }
} */

//Ascending order in array.(Bubble sort)
/* import java.util.Scanner;
public class Array{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int size = sc.nextInt();
        int arr[] = new int[size];
        int len;
        len = arr.length;
        int temp;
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
        for(int i = 0; i<len; i++)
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
        System.out.println("After sorting of array: ");
        for(int i = 0; i<len; i++)
        {
            System.out.println(arr[i]+" ");
        }
        
    }
} */

//Linear Search
/* import java.util.Scanner;
public class Array{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int size = sc.nextInt();
        int arr[] = new int[size];
        int len,i;
        len = arr.length;//length of the array.
        int search;
        System.out.println("Input Array elements: ");
        for( i=0; i<len; i++)
        {
            arr[i] = sc.nextInt();
        }
        System.out.println("print the elements of array: ");
        for( i = 0; i<len; i++)
        {
            System.out.println(arr[i]);
        }
        System.out.println("Enter the element you want to search: ");
        search = sc.nextInt();
        int count = 0;
        for( i=0; i<len; i++)
        {
            if(search == arr[i])
            {
                System.out.println("The Element is present at index : "+i);
                count++;
                break;
            }
        }
        if(count == 0)
        {
            System.out.println("Element is not present in the array: ");
        }
    }
} */

//Desending order
/* import java.util.Scanner;
public class Array{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int size = sc.nextInt();
        int arr[] = new int[size];
        int len;
        len = arr.length;
        int temp;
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
        for(int i = 0; i<len; i++)
        {
            for(int j=i+1; j<len; j++)
            {
                if(arr[j] > arr[i])
                {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println("After sorting of array: ");
        for(int i = 0; i<len; i++)
        {
            System.out.println(arr[i]+" ");
        }
    }
        
 } */

 //Binary Search
 /* import java.util.Scanner;
 public class Array{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int size = sc.nextInt();
        int arr[] = new int[size];
        int len,li,mi,hi;
        len = arr.length;
        hi = len - 1;
        li = 0;
        mi = (li + hi)/2;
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
        System.out.println("Enter the element you wanna search: ");
        int search = sc.nextInt();
        while(li <= hi)
        {
            if(arr[mi] == search)
            {
                System.out.println("Element is in the "+ mi +" index");
                break;
            }
            else if(arr[mi] < search)
            {
                li = mi + 1;
            }
            else
            {
                hi = mi - 1;
            }
            mi = (li + hi)/2;
        }
        if(li > hi)
        {
            System.out.println("Element not found");
        }
    }
 } */

 //largest element and smallest element in array
 /* import java.util.Scanner;
 public class Array{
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
        int max,min;
        max = arr[0];
        min = arr[0];
        for(int i=0; i<len; i++)
        {
            if(arr[i] > max)
            {
                max = arr[i];
            }
        }
        System.out.println("largest element is: "+max);
        for(int i=0; i<len; i++)
        {
            if(arr[i] < min)
            {
                min = arr[i];
            }
        }
        System.out.println("Smallest element is: "+min);
    }
 }
 */

 // kth largest element.
 /* import java.util.Scanner;
 public class Array{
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
        //now we will sort the array in desending
        int temp;
        for(int i=0; i<len; i++)
        {
            for(int j=i+1; j<len; j++)
            {
                if(arr[j] > arr[i])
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
        System.out.println("Input Kth largest element you want to search: ");
        int k = sc.nextInt();
        System.out.println(k+"th largest element is "+arr[k-1]+" it is in "+(k-1)+" th index");
    }
 } */

 //kth smallest element.
 /* import java.util.Scanner;
 public class Array{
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
        //now we will sort the array in Ascending order.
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
        System.out.println("Input Kth smallest element you want to search: ");
        int k = sc.nextInt();
        System.out.println(k+"th smallest element is "+arr[k-1]+" it is in "+(k-1)+" th index");
    }
 } */

 //dup;icate elements in array.
 /* import java.util.Scanner;
 public class Array{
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
        //now finding duplicate elements.
        System.out.println("Duplicate elements are:  ");
        for(int i=0; i<len; i++)
        {
            for(int j=i+1; j<len; j++)
            {
                if(arr[i]==arr[j] && i!=j)
                {
                    System.out.println(arr[j]);
                }
            }
        }
    }
 } */

 //insert an element
 /* import java.util.*;
 public class Array{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The size of the array: ");
        int size = sc.nextInt();
        int arr[] = new int[size];
        int len = arr.length;
        System.out.println("input elements in array: ");
        for(int i=0; i<len; i++)
        {
            arr[i] = sc.nextInt();
        }
        System.out.println("Print elements in array: ");
        for(int i=0; i<len; i++)
        {
            System.out.println(arr[i]);
        }
        System.out.println("Enter the element you want to enter: ");
        int x = sc.nextInt();
        System.out.println("Enter the position for the element: ");
        int pos = sc.nextInt();
        //inserting the element.
        for(int i=len-1; i>pos-1; i--)
        {
            arr[i] = arr[i-1];
        }
        arr[pos-1] = x;
        System.out.println("After inserting array becomes: ");
        for(int i=0; i<len; i++)
        {
            System.out.println(arr[i]);
        }
    }
 } */

 //delete an element from the array.
/* import java.util.*;
public class Array{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The size of the array: ");
        int size = sc.nextInt();
        int arr[] = new int[size];
        int len = arr.length;
        System.out.println("input elements in array: ");
        for(int i=0; i<len; i++)
        {
            arr[i] = sc.nextInt();
        }
        System.out.println("Print elements in array: ");
        for(int i=0; i<len; i++)
        {
            System.out.println(arr[i]);
        }
        System.out.println("Enter The element you want to delete: ");
        int x = sc.nextInt();
        for(int i=0; i<len; i++)
        {
            if( x==arr[i])
            {
                System.out.println("The element is in the index: "+i);
                for(int j=i; j<len-1; j++)
                {
                    arr[j] = arr[j+1];
                }
                break;
            }
            if(x == arr[len-1])
            {
                arr[len-1] = 0;
            }
        }
        System.out.println("After deletion Print elements in array: ");
        for(int i=0; i<len; i++)
        {
            System.out.println(arr[i]);
        }
    }
}  */

//sort an array without using inner forloop.
/* import java.util.Scanner;
public class Array{
    int len;
    int temp;
    public int[] sort(int[] arr)
    {
        len = arr.length;
        for(int i=0; i<len-1; i++)
        {
            if(arr[i] > arr[i + 1])
            {
                temp = arr[i];
                arr[i] = arr[i+1];
                arr[i+1] = temp;
                i = -1;
            }

        }
        return arr;
    }
    public static void main(String[] args)
    {
        Array obj = new Array();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of The array: ");
        int size = sc.nextInt();
        int arr1[] = new int[size];
        System.out.println("Input the elements in array: ");
        for(int i=0; i<arr1.length; i++)
        {
            arr1[i] = sc.nextInt();
        }
        System.out.println("Print elements in array: ");
        for(int i=0; i<arr1.length; i++)
        {
            System.out.println(arr1[i]);
        }
        int arr2[] = obj.sort(arr1);
        System.out.println("Print elements after sorting the array: ");
        for(int i=0; i<arr2.length; i++)
        {
            System.out.println(arr2[i]);
        }
    }
} */

// largest palindrome in an array.
/* import java.util.*;
public class Array{
    int temp; int sum=0;
    //sum will store the reverse of the number.
    int rem;
    public boolean palindrome(int n)
    {
        temp = n;
        while(temp != 0)
        {
            rem = temp % 10;
            sum = sum * 10 + rem;
            temp = temp/10;
        }
        if(sum == n)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Array obj = new Array();
        int larg = 0;
        System.out.println("Enter size of The array: ");
        int size = sc.nextInt();
        int arr1[] = new int[size];
        System.out.println("Input the elements in array: ");
        for(int i=0; i<arr1.length; i++)
        {
            arr1[i] = sc.nextInt();
        }
        // checking palindrome in array.
        Arrays.sort(arr1);
        for(int i=0; i<arr1.length; i++)
        {
            if(obj.palindrome(arr1[i]))
            {
                 larg = arr1[i];
            }
        }
        System.out.println("Largest palindrome in array is: "+ larg);
    }
} */

// rat food
/* import java.util.*;
public class Array{
public int Rat(int arr[]){
    int sum = 0;
    int count = 0;
    int n = arr.length;
    int r = 7;
    int unit = 2;
    int result = r * unit;
    for(int i=0; i<n; i++)
    {
        if(sum<=result)
        {
            sum = sum + arr[i];
            count++;
        }
    }

    return count;
  }
  public static void main(String[] args)
  {
    Array obj = new Array();
    int arr[] = {2, 8, 3, 5, 7, 4, 1, 2};
    int a = obj.Rat(arr);
    System.out.println(a);
  }
} */

//check if an array is palindrome
/* import java.util.*;
public class Array{
    public boolean isPalindrome(int arr[])
    {
        int len = arr.length;
        int temp[] = new int[len];
        int  k = 0;
        for(int i=len-1; i>=0; i--)
        {
            temp[k] = arr[i];
            k++;
        }
        int flag = 0;
        for(int i=0; i<len; i++)
        {
            if(temp[i] != arr[i])
            {
                flag = 1;
            }
        }
        if(flag == 1)
        {
            return false;
        }
        else
        {
            return true;
        }
    }
    public static void main(String[] args)
    {
        Array obj = new Array();
        int arr[] = {3,6,6,3};
        boolean is = obj.isPalindrome(arr);
        if(is)
        {
            System.out.println("Array is palindrome");
        }
        else
        {
             System.out.println("Array is not palindrome");
        }
    }
} */
