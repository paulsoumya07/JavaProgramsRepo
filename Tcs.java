

//clockwise(Right) rotation of array
/* import java.util.*;
public class Tcs{
    public int[] clockwise(int arr[], int k)
    {
        int len = arr.length;
        int index = 0;
        int[] temp = new int[len];
        for(int i=k; i<len; i++)
        {
            temp[i] = arr[index];
            index++;
        }
        for(int i=0; i<k; i++)
        {
            temp[i] = arr[index];
            index++;
        }
        for(int i=0; i<len; i++)
        {
            arr[i] = temp[i];
        }
        
        return arr;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Tcs obj = new Tcs();
        int a[] = {1,2,3,4,5};
        int k = 2;
        int result[] = obj.clockwise(a, k);
        int length = result.length;
        for(int i=0; i<length; i++)
        {
            System.out.print(result[i]+" ");
        }
    }
} */

//Left rotation of array
/* import java.util.*;
public class Tcs{
    public int[] anticlockwise(int arr[], int k)
    {
        int len = arr.length;
        int index = 0;
        int[] temp = new int[len];
        for(int i=k; i<len; i++)
        {
            temp[index++] = arr[i];
        }
        for(int i=0; i<k; i++)
        {
            temp[index++] = arr[i];
        }
        for(int i=0; i<len; i++)
        {
            arr[i] = temp[i];
        }
        
        return arr;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Tcs obj = new Tcs();
        int a[] = {11,23,32,45,55,67,70};
        int k = 2;
        int result[] = obj.anticlockwise(a, k);
        int length = result.length;
        for(int i=0; i<length; i++)
        {
            System.out.print(result[i]+" ");
        }
    }
} */

//binary to decimal and decimal to binRY
/* import java.util.*;
public class Tcs{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp = n;
        int arr[] = new int[1000];
        int index = 0;
        while(temp !=0)
        {
           arr[index++] = temp % 2;
           temp = temp / 2;
        }
        int arr1[] = new int[index];
        int a = 0;
        for(int i=index-1; i>=0; i--)
        {
            arr1[a++] = arr[i];
        }
        int sum = 0;
        int b = index-1;
        for(int i=0; i<index; i++)
        {
            sum = sum +(int) Math.pow(2, i) * arr[b--];
        }
        System.out.println(sum);
    }
} */

/* import java.util.*;
public class Tcs{
    public int number(int n, int R)
    {
        int temp = n;
        int sum = 0;
        int a;
        while(temp != 0)
        {
            a = temp % 10;
            sum = sum + a;
            temp = temp / 10;
        }
        int mult = sum * R;
        int b;
        int result = 0;
        while(mult != 0)
        {
            b = mult % 10;
            result = result + b;
            mult = mult / 10;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Tcs obj = new Tcs();
        int n = sc.nextInt();
        int R = sc.nextInt();
        int result = obj.number(n, R);
        System.out.println(result);
    }
} */

//Chocolate Factory
/* import java.util.*;
public class Tcs{
    public static void pushZero(int arr[])
    {
        int len = arr.length;
        int temp[] = new int[len];
        int j=0;
        for(int i=0; i<len; i++)
        {
            if(arr[i] != 0)
            {
                temp[j++] = arr[i];
            }
        }
        System.out.print("THe array is: ");
        for(int i=0; i<len; i++ )
        {
            System.out.print(temp[i]+" ");
        }
    }
    public static void main(String[] args) {
        int arr[] = {4,8,2,0,0,5};
        pushZero(arr);

    }
} */

//count number of sundays within given period of time
/* import java.util.*;
public class Tcs{
    public int countSundays(String str, int num)
    {
        String arr[] ={"mon","tue","wed","thu","fri","sat","sun"};
        int len = arr.length;
        int sum = 0;
        // count is the number of days after sunday will arrive.
        int count = 0;
        // count2 is the number of sunday
        int count2 = 0;
        for(int i=0; i<len; i++)
        {
            if(arr[i] == str)
            {
               count = len - i - 1;
               while( sum <= num)
               {
                 sum = sum + (count +1);
                 count2++;
               }
            }
        }
        if(count2 > 0)
        {
            return count2;
        }
        return 0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Tcs obj = new Tcs();
        System.out.println("Enter Num: ");
        int num = sc.nextInt();
        System.out.print("Enter day:");
        String str = "tue";
        int a = obj.countSundays(str, num);
        System.out.println("Sundays are: ");
        System.out.println(a);
        sc.close();
        
    }
} */

// counting vallyes
/* import java.util.*;
public class Tcs{
    public int CountingValleys(String str, int n)
    {
        int level = 0;
        char ch;
        int count = 0;
        // count is the number of valleys
        for(int i=0; i<n; i++)
        {
           ch = str.charAt(i);
           if( ch == 'U')
           {
             level = level + 1;
           }
           else
           {
             level = level - 1;
           }
           if( ch == 'U' && level == 0)
           {
             count++;
           }
        }
        return count;
    }
    public static void main(String[] args) {
        Tcs ob = new Tcs();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The String - ");
        String a = sc.nextLine();
        int num = a.length();

        int result = ob.CountingValleys(a, num);
        System.out.println("valleys are- "+result);
        sc.close();
    }
} */

// duplicate elements in an array
import java.util.*;
public class Tcs{
    public static void DuplicateElements(int arr[])
    {
        int len = arr.length;
        int temp[] = new int[len];
        int index = 0;
        for(int i=0; i<len; i++)
        {
            int j;
            for(j=0; j<i; j++)
            {
                if(arr[i] == arr[j] && i != j)
                {
                    temp[index++] = arr[i];
                    break;
                }
            }
        }

        System.out.println("Duplicate elemnts are: ");
        Arrays.sort(temp);
        for(int i=0; i<len-1; i++)
        {
            if(temp[i] != temp[i+1])
            {
            System.out.println(temp[i]);
            }
        }
    }
    public static void main(String[] args) {
        int arr[] = {1,2,2,4,5,9,3,3,8,8,2,2,8,9};
        DuplicateElements(arr);
    }
}

// right circulae rotation
/* import java.util.*;
public class Tcs{
    public int [] RotateArray(int arr[], int k)
    {
        int len = arr.length;
        int temp[] = new int[len];
        int index = 0;

        for(int i=k; i<len; i++)
        {
           temp[i] = arr[index++];
        }
        for(int i=0; i<k; i++)
        {
           temp[i] = arr[index++];
        }

        return temp;
    }

    public static void main(String[] args) {
        Tcs ob = new Tcs();
        int arr[] = {1,2,3};
        int k = 2;
         int a[] = ob.RotateArray(arr, k);
         for(int i=0; i<a.length; i++)
         {
            System.out.println(a[i]);
         }
    }
} */

/* making a series where all prime positions are power of 2
perfect square position is power of 3
remaining positions are sum of two previous values. */
/* import java.util.*;
public class Tcs{
    public boolean checkPrime(int n)
    {
        if(n==0 || n==1)
        {
            return false;
        }
        for(int i=2; i<=n/2; i++)
        {
            if(n % i == 0)
            {
                return false;
            }
        }
        return true;
    }

    public boolean checkSquare(int n)
    {
        for(int i=1; i<=n; i++)
        {
            if( i * i == n)
            {
                return true;
            }
        }
        return false;
    }

    public int Series(int range, int term)
    {
        int arr[] = new int[range];
        int pow2 = 2;
        int pow3 = 3;
        int pos = 0; // it is the position
        for(int i=0; i<2; i++)
        {
            arr[i] = 1;
        }

        for(int i=2; i<range; i++)
        {
            pos = i + 1; // ith index means i+1 th position
            if(checkPrime(pos))
            {
               arr[i] = pow2;
               pow2 = pow2 * 2;
            }
            else if(checkSquare(pos))
            {
                arr[i] = pow3;
                pow3 = pow3 * 3;
            }
            else
            {
                arr[i] = arr[i-1] + arr[i - 2];
            }
        }
        return arr[term - 1]; //term is the position so we have to return index
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Tcs ob = new Tcs();
        System.out.println("Enter the range - ");
        int range = sc.nextInt();
        System.out.println("Enter the term - ");
        int term = sc.nextInt();

        int a = ob.Series(range, term);
        System.out.println("number is " + a);
        sc.close();
    }
} */

//given an array of integers find nearest smallest numbers for every elements such that the smaller element is on the left side.
/* public class Tcs{
    public int[] smallestNumbers(int arr[])
    {
         int len = arr.length;
         int temp[] = new int[len];
         int index = 1;
         temp[0] = -1;
         for(int i=1; i<len; i++)
         {
            for(int j=i; j>=0; j--)
            {
                if(arr[i] > arr[j] && i != j)
                {
                    temp[index++] = arr[j];
                    break;
                }
            }
         }
         for(int i=0; i<temp.length; i++)
         {
             if(temp[i] == 0)
             {
                temp[i] = -1;
             }
         }
         return temp;
    }

    public static void main(String[] args) {
        Tcs obj = new Tcs();
        int arr[] = {3,2,1};
        int a[] = obj.smallestNumbers(arr);
        System.out.println("output is: ");
        for(int i=0; i<a.length; i++)
        {
            System.out.println(a[i]);
        }
    }
} */

/* given array of integers, find an index such that the sum od elements at lower index 
is equal to the sum of higher index, if no such index exist the return -1 */
/* public class Tcs{
    public int equalIndex(int arr[])
    {
        int sum_left;
        int sum_right;
        int len = arr.length;
        
        for(int i=0; i<len; i++)
        {
            sum_left = 0;
            for(int p=0; p<i; p++)
            {
                sum_left = sum_left + arr[p];
            }
            sum_right = 0;
            for(int q=i+1; q<len; q++)
            {
                sum_right = sum_right + arr[q];
            }

            if(sum_left == sum_right)
            {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Tcs obj = new Tcs();
        int arr[] = {-7,1,5,2,-4,3,0};
        int a = obj.equalIndex(arr);
        System.out.println("equal index is: "+ a);
    }
} */

/*given an array of n integers
task is to rplace elements with its rank in the array*/

/* import java.util.*;
public class Tcs{
    public int[] replaceRank(int arr[])
    {
        int len = arr.length;
        int arr2[] = new int[len];

        for(int i=0; i<len; i++)
        {
            arr2[i] = arr[i];
        }
        Arrays.sort(arr2);
        // crateing an array with same length to store the rank as per the value.
        int temp[] = new int[len];
        int index = 0;
        for(int i=0; i<len; i++)
        {
            for(int j=0; j<len; j++)
            {
                if(arr[i] == arr2[j])
                {
                  temp[index++] = j+1;
                  break;
                }
            }
        }
        return temp;
    }
    public static void main(String[] args) {
        Tcs obj = new Tcs();
        int arr[] = {20,15,26,26,98,6};
        int a [] = obj.replaceRank(arr);
        System.out.println("after replacing rank is: ");
        for(int i=0; i<a.length; i++)
        {
            System.out.print(a[i]+" ");
        }
    }
} */