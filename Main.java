/* import java.util.*;
import java.io.*;
public class Main {
    public int Mathchallange(int num)
    {
        int temp;
        temp = num;
        int sum = 0;
        for(int i=0; i<=temp; i++)
        {
            sum = sum + i;
        }
        num = sum;
        return num;
    }
    public static void main(String[] args)
    {
        Main obj = new Main();
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int result = obj.Mathchallange(x);
        System.out.println(result);
    }
} */

/* import java.util.*;
import java.io.*;
public class Main {
    public int Mathchallange(int [] arr)
    {
        int len;
        len = arr.length;
        int count=0;
        for(int i=1; i<len-1; i++)
        {
            if(arr[i] < arr[i + 1] && arr[i]<arr[i-1] || arr[i] > arr[i+1] && arr[i] > arr[i-1])
            {
                count = i;
            }
        }
        return count;
    }
    public static void main(String[] args)
    {
        Main obj = new Main();
        Scanner sc = new Scanner(System.in);
        int arr[] = {-4, -2, 9, 10};
        int result = obj.Mathchallange(arr);
        System.out.println(result);
    }
} */

/* import java.util.Scanner;
public class Main{
   public static void main(String[] args)
   {
       Scanner sc = new Scanner(System.in);
       String str;
       System.out.println("Enter The String: ");
       str = sc.nextLine();
       String [] words = str.split("(?<!^)(?=[A-Z])");
       for(int i=0; i<words.length; i++)
       {
           System.out.println(words[i].toUpperCase());
       }
   }
}  */

/* import java.util.*;
public class Main{
    public static void main(String[] args)
    {
        String str = "IAmagooDboY";
        str = str + " ";
        int len = str.length();
        String newstr = "";
        char ch,ch1;
        for(int i=0; i<len; i++)
        {
            ch = str.charAt(i);
            if(ch>='A' && ch<='Z')
            {
               ch1 = (char) (ch + 32);
            }
            else if(ch>='a' && ch<='z')
            {
                ch1 = (char) (ch - 32);
            }
            else
            {
                ch1 = ch;
            }
            newstr = newstr + ch1;
        }
        String[] words = newstr.split("\\s");
        for(String a: words)
        {
            System.out.println(a);
        }
    }
} */

// password checker
/* import java.util.*;
public class Main{
     public void CheckPassword(char str[], int n)
     {
        int num = 0;
        int caps = 0;
        if(n<4)
        {
            System.out.println("0");
        }
        if(str[0]>= '0' && str[0]<='9')
        {
            System.out.println("0");
        }
        for(int i=1; i<n; i++)
        {
           if(str[i] == ' ' || str[i] == '/')
           {
                System.out.println("0");
           }
        }
        for(int i=0; i<n; i++)
        {
            if(str[i] >= '0' && str[i] <= '9')
            {
               num++;
            }
            else if(str[i] >= 'A'&& str[i] <= 'Z')
            {
                caps++;
            }
        }
        if( num>=1 && caps>=1)
        {
             System.out.println("1");
        }
     }
     public static void main(String[] args)
     {
        Scanner sc = new Scanner(System.in);
        Main obj = new Main();
        System.out.println("Enter Password: ");
        char str[] = sc.next().toCharArray();
        int n = str.length;
        obj.CheckPassword(str, n);
     }
} */

/* import java.util.*;
public class Main{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Array: ");
        char str[] = sc.next().toCharArray();
        int len = str.length;
        int sum = 0;
        for(int i=0; i<len; i++)
        {
            if(str[i] == 'A')
            {
                sum = sum + 1;
            }
            else if(str[i] == 'B')
            {
                sum = sum + 10;
            }
            else if(str[i] == 'C')
            {
                sum = sum + 100;
            }
            else if(str[i] == 'D')
            {
                sum = sum + 1000;
            }
            else if(str[i] == 'E')
            {
                sum = sum + 10000;
            }
            else if(str[i] == 'F')
            {
                sum = sum + 100000;
            }
            else if(str[i] == 'G')
            {
                sum = sum + 100000;
            }
            else
            {
                sum = sum + 0;
            }
        }
        System.out.println("Sum is "+sum);
    }

} */

/* import java.util.*;
public class Main{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int arr[] = {2, 3, 4, 5, 6};
        int k = 4;
        int N = 5;
        int count = k - 1;
        int sum = 1;
        int div = 2;
        while(count!=0)
        {
            int flag = 0;
            for(int i=0; i<N; i++)
            {
                if(div % arr[i]==0)
                {
                    flag = 1;
                }
            }
            if(flag==0)
            {
             sum = sum + div;
              count--;
            }
            div++;
           
        }
        System.out.println(sum);
    }
} */

/* import java.util.Scanner;
public class Main{
    public int difSum(int m, int n)
    {
    int sum1 = 0;
    int sum2 = 0;
    
        for(int i=1; i<=m; i++)
        {
            if(i%n==0)
            {
                sum1 = sum1 + i;
            }
            else
            {
                sum2 = sum2 + i;
            }
        }
        return sum2 - sum1;
    }
    public static void main(String[] args)
    {
        int m = 20;
        int n = 4;
        Main obj = new Main();
        int result = obj.difSum(m, n);
        System.out.println(result);
    }
} */

//number of occurence
/* import java.util.*;
public class Main{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The String: ");
        String str = sc.nextLine();
        str = str.toLowerCase();
        char a[] = str.toCharArray();
        int len = a.length;
        int result = 1;
        int fact1 = 1;
        for(int i=1; i<=len; i++)
        {
            fact1 = fact1 * i;
        }
        result = result * fact1;
        int result2 = 1;
        int fact2;
        for(char ch='a' ; ch<='z'; ch++)
        {
            int count = 0;
            for(int i=0; i<len; i++)
            {
                if(ch == a[i])
                {
                    count++;
                }
            }
            if(count !=0 )
            {
                System.out.println(ch+"is"+count+"times");
                fact2 = 1;
                for(int i=1; i<=count; i++)
                {
                    fact2 = fact2 * i;
                }
                result2 = result2 * fact2;
            }
        }
        result = result/result2;
        System.out.println(result);
    }
} */

//trailing zero
/* import java.util.*;
public class Main{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The number: ");
        int n = sc.nextInt();
        int fact = 1;
        for(int i=1; i<=n; i++)
        {
            fact = fact*i;
        }
        char ch[] = String.valueOf(fact).toCharArray();
        int len = ch.length;
        int count = 0;
        for(int i=len - 1; i>=0; i--)
        {
            if( ch[i] == '0')
            {
                count++;
            }
            else
            {
                break;
            }
        }
        System.out.println("Number of zero is: "+count);
    }
} */

/* import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string");
        String str=sc.nextLine();
        int n=str.length();
        int[] count=new int[n];
        int res=1;
        int num=1;
        for(int i=n;i>0;i--){
          res=res*i;
        }
        for(int i=0;i<n;i++){
          for(int j=i;j<n;j++){
            if(str.charAt(i)==str.charAt(j)){
                   count[i]++;
            }
        }
        for(int j=0; j<count.length; j++)
        {
            System.out.println(count[i]);
        }
        }
        for(int i=0;i<count.length;i++){
            num=num*count[i];
        }

        System.out.println(res/num);

    }
 */

//import java.util.*;   
//Creating RemoveDuplicatesExample1 class  
class Main    
{   
    //Creating removeDuplicates() method to remove duplicates from array  
    static void removeDuplicate(int str[], int length)   
    {   
        //Creating index variable to use it as index in the modified string   
        int index = 0;   
    
        // Traversing character array  
        for (int i = 0; i < length; i++)   
        {   
              
            // Check whether str[i] is present before or not   
            int j;   
            for (j = 0; j < i; j++)    
            {   
                if (str[i] == str[j])   
                {   
                    break;   
                }   
            }   
    
            // If the character is not present before, add it to resulting string   
            if (j == i)    
            {   
                str[index++] = str[i];   
            }   
        }
        for(int i=0; i<index; i++)
        {   
        System.out.println(str[i]);   
        }
    }   
    
    // main() method starts  
    public static void main(String[] args)   
    {   
        //String info = "javaTpoint javapoint";  
        //Converting string to character array  
        int str[] = {1,1,2};  
        //Calculating length of the character array  
        int len = str.length;   
        //Calling removeDuplicates() method to remove duplicate characters  
        removeDuplicate(str, len);   
    }   
}    

//fibonacci
/* import java.util.*;
public class Main {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int num=sc.nextInt();
        int a=0;
        int b=1;
        int c=0;
        for(int i=1;i<=num;i++){
            
            for(int j=0;j<i;j++){
               
                a=b;
                b=c;
                c=a+b;
                System.out.print(c+" ");
            }
            System.out.println("\n");
        }
    
       
    }
    
} */

/* //binary to decimal
import java.util.*;
public class Main{
    public int Decimal(int n)
    {
        int temp;
        temp = n;
        int sum = 0;
        int rem;
        int count = 0;
        while(temp != 0)
        {
           rem = temp % 10;
           int pow = 1;
           for(int i=1; i<=count; i++)
           {
            pow = pow * 2;
           }
           sum = sum + rem * pow;
           count++;
           temp = temp/10;
        }
        return sum;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Main obj = new Main();
        System.out.print("Enter a Binary number: ");
        int x = sc.nextInt();
        int result = obj.Decimal(x);
        System.out.println("decimal value is: "+result);
    }

} */

//maimum number of toys.
/* import java.util.*;
public class Main{
    public int getMaxToys(int prices[], int money)
    {
        int count, sum;
        int len = prices.length;
        int temp[] = new int[1000];
        sum = count =0;
        for(int i=0; i<len; i++)
        {
            sum = sum + prices[i];
            if(sum<=money)
            {
                count++;
                temp[i] = count;
            }
            else{
                sum = 0; 
                count = 0;
            }
        }
        Arrays.sort(temp);
        return temp[temp.length-1];
    }
    public static void main(String[] args)
    {
        Main obj = new Main();
        int arr[] = {1,4,5,3,2,1,6};
        int money = 6;
        int result = obj.getMaxToys(arr, money);
        System.out.println(result);
    }
} */

//product format of a integer.
/* import java.util.*;
public class Main{
    public void formatProduct(int a, int b)
    {
        int temp;
        int product = 1;
        for(int i=a; i<=b; i++)
        {
            product = product * i;
        }
        temp = product;
        int count = 0;
        int rem;
        while(temp != 0)
        {
            rem = temp % 10;
            temp = temp/10;
            if(rem == 0)
            {
                count++;
            }
            else{
                break;
            }
        }
        if(count>=1)
        {
           int pow = 1;
           for(int i=1; i<=count; i++)
           {
               pow = pow * 10;
           }
           product = product/pow;
           System.out.println(product+"*"+10+"^"+count);
        }
        else
        {
            System.out.println(product+"*"+10+"^"+count);
        }
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Main obj = new Main();
        int a = sc.nextInt();
        int b = sc.nextInt();
        obj.formatProduct(a,b);
    }
} */

//square root of anumber.
/* import java.util.*;
public class Main{
    public int sqrto(int x)
    {
        if(x==0 || x == 1)
        {
            return x;
        }
        int num = 1;
        int result= 1;
        while(result<=x)
        {
            num++;
            result = num*num;
        }
        return num-1;
    }

    public static void main(String[] args)
    {
        Main obj = new Main();
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int result = obj.sqrto(x);
        System.out.println(result);
    }
} */

//reverse word in a string
/* class Main {
   public String reverseWords(String s) {
       s = s.trim();
       String words[] = s.split("\\s+");
       int len = words.length;
       for(int i=0; i<len; i++)
       {
           System.out.println(words[i]);
       }
       String str="";
       for(int i=len-1; i>0; i--)
       {
           str = str + words[i] + " ";
       }
      return str + words[0];
   }
   public static void main(String[] args)
   {
       Main obj = new Main();
       String str = obj.reverseWords("Good   Boy  ");
       System.out.println(str);
   }
} */

//next greater element.
/* import java.util.*;

public class Main {
    public void nextGreater(int arr[]) {
        int len = arr.length;
        for (int i = 0; i < len; i++) {
            int next = -1;
            for (int j = i + 1; j < len; j++) {
                if (arr[i] < arr[j]) {
                    next = arr[j];
                    break;
                }
            }
            System.out.println(arr[i] + " next elemennt is = " + next);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Main obj = new Main();
        System.out.println("Enter The size of the Array: ");
        int size = sc.nextInt();
        int arr[] = new int[size];
        int len = arr.length;
        System.out.println("Enter Elements in array: ");
        for (int i = 0; i < len; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Calling the function: ");
        obj.nextGreater(arr);
    }
}  */

//merge two sorted arrays and print them in descending order.
/* import java.util.*;
public class Main{
    public void mergeArray(int arr1[], int arr2[])
    {
        int len1 = arr1.length;
        int len2 = arr2.length;
        int len3 =  len1 + len2;
        int arr3[] = new int[len3];
        for(int i=0; i<len1; i++)
        {
            arr3[i] = arr1[i];
        }
        for(int i=0; i<len2; i++)
        {
            arr3[i+len1] = arr2[i];
        }
        Arrays.sort(arr3);
        System.out.println("Print The elements in array in descending order: ");
        for(int i=len3-1; i>=0; i--)
        {
            System.out.print(arr3[i]+" ");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Main obj = new Main();
        System.out.println("Enter The size of the Array1: ");
        int size1 = sc.nextInt();
        int arr1[] = new int[size1];
        int len1 = arr1.length;
        System.out.println("Enter Elements in array1: ");
        for (int i = 0; i < len1; i++) {
            arr1[i] = sc.nextInt();
        }
        System.out.println("Enter The size of the Array2: ");
        int size2 = sc.nextInt();
        int arr2[] = new int[size2];
        int len2 = arr2.length;
        System.out.println("Enter Elements in array2: ");
        for (int i = 0; i < len2; i++) {
            arr2[i] = sc.nextInt();
        }
        System.out.println("Calling the function: ");
        obj.mergeArray(arr1,arr2);
    }
} */

//HCF of two numbers.
/* import java.util.*;
public class Main{
    public int hcf(int a, int b)
    {
        int temp;
        int gcd = 0;
        while(b!=0)
        {
           temp = b;
           b = a % b;
           a = temp;
        }
        gcd = a;
        return gcd;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Main obj = new Main();
        System.out.println("Enter two numbers: ");
        int x = sc.nextInt();
        int y = sc.nextInt();
        int result = obj.hcf(x,y);
        System.out.println("GCD of "+x+" and "+y+" is "+result);
    }
} */

//first repeating character in a string.
/* import java.util.*;
public class Main{
    public void Repeat(String str)
    {
        int len = str.length();
        char temp;
        char ch = ' ';
        boolean found = false;
        for(int i=0; i<len; i++)
        {
            temp = str.charAt(i);
            for(int j=i+1; j<len; j++)
            {
                if(temp == str.charAt(j))
                {
                    ch = str.charAt(j);
                    System.out.println("First repeating character is: "+ch);
                    found = true;
                    break;
                }
            }
            if(found)
            {
                break;
            }
        }
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Main obj = new Main();
        System.out.println("Enter The String: ");
        String str = sc.nextLine();
        obj.Repeat(str);
    }
} */

//Square root of a number;
/* import java.util.*;
import java.lang.Math;
public class Main{
    public int squareRoot(int n)
    {
        int start = 1;
        int end = n;
        int mid ;
        while(start<=end)
        {
            mid = start + (end - start)/2;
            if((long)(mid * mid) > (long)n)
            {
                end = mid - 1;
            }
            else if(mid * mid == n)
            {
                return mid;
            }
            else
            {
                start  = mid + 1;
            }
        }
        return Math.round(end);
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Main obj = new Main();
        System.out.println("Enter The number: ");
        int a = sc.nextInt();
        int result = obj.squareRoot(a);
        System.out.println("Square root of "+a+" is "+result);
    }
} */

//Two strings are anagram or not
/* import java.util.*;
public class Main{
    public boolean anagram(String str1, String str2)
    {
        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();
        int len1 = str1.length();
        int len2 = str2.length();
        if(len1 != len2)
        {
            return false;
        }
        char a[] = str1.toCharArray();
        char b[] = str2.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        for(int i=0; i<len1; i++)
        {
            if(a[i] != b[i])
            {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Main obj = new Main();
        System.out.println("Enter two Strings: ");
        String c = sc.nextLine();
        String d = sc.nextLine();
        boolean found = obj.anagram(c, d);
        if(found)
        {
            System.out.println("Two strings are anagram.");
        }
        else{
            System.out.println("Two strings are not anagram.");
        }
    }
} */

//fibonacci triangle
/* import java.util.*;
public class Main{
    int a;
    int b;
    int sum;
    public void triangle(int n)
    {
        int i,j;
        for(i=1; i<=n; i++)
        {
            a = 0;
            b = 1;
            sum = 0;
            for(j=1; j<=i; j++)
            {
                sum = a + b;
                System.out.print(sum);
                a = b;
                b = sum;
            }
            System.out.print("\n");
        }
    }
    public static void main(String[] args)
    {
        Main obj = new Main();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter THe term: ");
        int a = sc.nextInt();
        obj.triangle(a);
    }
} */

//decimal to binary
/* import java.util.*;
public class Main{
    public void binary(int n)
    {
        int temp;
        temp = n;
        int arr[] = new int[1000];
        int index = 0;
        while(temp!=0)
        {
           arr[index] = temp % 2;
           temp = temp / 2;
           index++;
        }
        for(int i=index-1; i>=0; i--)
        {
            System.out.print(arr[i]);
        }
    }
    public static void main(String[] args)
    {
        Main obj = new Main();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The decimal number: ");
        int a = sc.nextInt();
        obj.binary(a);
    }
} */

//check the first occurence with x;
/* import java.util.*;
public class Main{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
		System.out.println("Enter thr size of the array: ");
		int n = sc.nextInt();
		int arr[] = new int[n];
        System.out.println("Input in array");
        for(int i=0; i<n; i++)
        {
            arr[i] = sc.nextInt();
        }
		System.out.println("Enter the number: ");
		int x = sc.nextInt();
		boolean found = false;
        int next = 0;
		for(int i=0; i<n; i++)
		{
			for(int j=i+1; j<n; j++)
			{
				if(arr[i]==arr[j])
				{
					next = arr[j];
					found = true;
					break;
				}
			}
			if(found)
			{
				break;
			}
		}
        if(next == x)
        {
           System.out.println(x);
        }
        else{
            System.out.println(-1);
        }
    }
    
} */

//armstrong number
/* import java.util.*;
public class Main{
    public int armstrong(int n)
    {
        int temp1, temp2;
        int rem;
        temp1 = n;
        temp2 = n;
        int count = 0;
        int sum = 0;
        int pow;
        while(temp1 != 0)
        {
           temp1 = temp1/10;
           count++;
        }
        while(temp2!=0)
        {
            rem = temp2 % 10;
            pow = 1;
            for(int i=1; i<=count; i++)
            {
                pow = pow * rem;
            }
            sum = sum + pow;
            temp2 = temp2/10;
        }
        return sum;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Main obj = new Main();
        System.out.println("Enter The Number: ");
        int a = sc.nextInt();
        int result = obj.armstrong(a);
        if(result == a)
        {
            System.out.println("it is a armstrong number.");
        }
        else
        {
            System.out.println("it is not a armstrong number");
        }
    }
} */

//rotate an array
/* import java.util.* ;
import java.io.*; 
class Main {
	
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array: ");
		int n = sc.nextInt();
		int arr[] = new int[n];
		int temp[] = new int[n];
        System.out.println("how many terms you wqnt to rotate: ");
		int k = sc.nextInt();
        System.out.println("input array:");
		for(int i=0; i<n; i++)
		{
			arr[i] = sc.nextInt();
		}
		int index = 0;
		for(int i=k; i<n; i++)
		{
            temp[index] = arr[i];
			index++;
		}
		for(int i=0; i<k; i++)
		{
			temp[index] = arr[i];
			index++;
		}
		for(int i=0; i<n; i++)
		{
			arr[i] = temp[i];
		}
        System.out.println("print array after rotate: ");
		for(int i=0; i<n; i++)
		{
			System.out.println(arr[i]);
		}
		
	} 
}*/

//repeating chatracter in array
/*import java.util.*;
public class Main{
    public void repeat(int arr[])
    {
        int len = arr.length;
        int temp[] = new int[len];
        int k=0;
        for(int i=0; i<len; i++)
        {
            for(int j=i+1; j<len; j++)
            {
                if(arr[i] == arr[j])
                {
                    temp[k++] = arr[i];
                    break;
                }
            }
        }
        System.out.println("duplicate elements are: ");
        for(int i=0; i<k; i++)
        {
            if(temp[i]!=temp[i+1])
            {
                System.out.print(temp[i]+" ");
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Main obj = new Main();
        int arr[]= {1,1,1,1,2,3,4,4,4};
        obj.repeat(arr);
    }
}*/

//non repeating element in array
/* import java.util.*;
public class Main{
    public void nonrepeat(int arr[])
    {
        int len = arr.length;
        int count;
        for(int i=0; i<=9; i++)
        {
            count = 0;
            int j;
            for( j=0; j<len; j++)
            {
                if(i == arr[j])
                {
                    count++;
                }
            }
            if(count == 1)
            {
                System.out.println(i+" is"+count+" times");
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Main obj = new Main();
        int arr[]= {1,2,3,4,5};
        obj.nonrepeat(arr);
    }
} */

//right rotate in array
/* import java.util.* ;
import java.io.*; 
class Main {
	
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array: ");
		int n = sc.nextInt();
		int arr[] = new int[n];
		int temp[] = new int[n];
        System.out.println("how many terms you wqnt to rotate: ");
		int k = sc.nextInt();
        System.out.println("input array:");
		for(int i=0; i<n; i++)
		{
			arr[i] = sc.nextInt();
		}
		int index = n-1;
		for(int i=k; i>=0; i--)
		{
            temp[index] = arr[i];
			index--;
		}
		for(int i=n-1; i>=k+1; i--)
		{
			temp[index] = arr[i];
			index--;
		}
		for(int i=0; i<n; i++)
		{
			arr[i] = temp[i];
		}
        System.out.println("print array after rotate: ");
		for(int i=0; i<n; i++)
		{
			System.out.print(arr[i]+" ");
		}
		
	} 
} */

// check given three Strings are anagram or not.
/* import java.util.Arrays;
public class Main{
    static String Solve(String s1, String s2, String s3)
    {
        String result1 = "YES";
        String result2 = "NO";

        if( s1.length() == s2.length() && s1.length() == s3.length())
        {
            char[] ch1 = s1.toCharArray();
            char[] ch2 = s2.toCharArray();
            char[] ch3 = s3.toCharArray();

            Arrays.sort(ch1);
            Arrays.sort(ch2);
            Arrays.sort(ch3);

            if(Arrays.equals(ch1, ch2) && Arrays.equals(ch1, ch3))
            {
                return result1;
            }
            else
            {
                return result2;
            }

        }
        else
        {
            return result2;
        }
    }

    public static void main(String[] args) {
        Main obj = new Main();

        String s1 = "abbc";
        String s2 = "abcb";
        String s3 = "bbac";

        String a = Solve(s1, s2, s3);
        System.out.println(a);

} */

//Train reservation System.

/* import java.util.*;
class Passenger{
   int seatReserve;
   boolean a;
   public Passenger(int seatReserve)
   {
       this.seatReserve = seatReserve;
   }

   public int getReserveSeats()
   {
       return seatReserve;
   }

   public boolean reserveSeats(int numSeats, Train train)
   {
        return train.reserveSeats(numSeats);
   }
}


class Train{
  int totalSeats;
  int availableSeats;
  public Train(int totalSeats)
  {
    this.totalSeats = totalSeats;
    this.availableSeats = totalSeats;
  }
  
  public boolean checkAvaliability(int numSeats)
  {
    if(availableSeats >= numSeats)
    { 
        availableSeats = availableSeats - numSeats;
        return true;
    }
        return false;
  }

  public boolean reserveSeats(int numSeats)
  {
    if(availableSeats >= numSeats)
    {
        availableSeats = availableSeats - numSeats;
        return true;
    }
    return false;
  }

  public int getAvailableSeats()
  {
    return availableSeats;
  }

}


class ReservationSystem{
  public void displayStatus(Train train,Passenger passenger)
  {
    System.out.println("Available Seats: "+train.getAvailableSeats());
    System.out.println("Reserved Seats: "+passenger.getReserveSeats());
  }

}


class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalSeats = sc.nextInt();
        int numSeatsToCheck = sc.nextInt();
        int numSeatsToReserve = sc.nextInt();

        Train train = new Train(totalSeats);
        Passenger passenger = new Passenger(numSeatsToReserve);
        ReservationSystem rs = new ReservationSystem();

        System.out.println(train.checkAvaliability(numSeatsToCheck));
        System.out.println(passenger.reserveSeats(numSeatsToReserve,train));
        rs.displayStatus(train,passenger);
        sc.close();
    }
} */

/* import java.util.*;
public class Main{
    public static void main(String[] args){
        int sea_level=0;
        int valey=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the s:");
        String s=sc.nextLine();
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)=='U'){
                sea_level=sea_level+1;
            }
            else{
                sea_level=sea_level-1;
            }
            if(s.charAt(i)=='U' && sea_level == 0){
                valey+=1;
            }
            
        }
        System.out.print(valey);
        
    } 
}*/

/* import java.util.*;
class Main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the length of array - ");
        int n=sc.nextInt();
        int[] arr1=new int[n];
       System.out.println("enter elements in array - ");
        for(int i=0;i<n;i++){
            arr1[i]=sc.nextInt();
        }
        System.out.println("Enter rotATION");
        int m=sc.nextInt();
         int[] arr2=new int[n];
         for(int i=0;i<n;i++)
         {
             while(i+m<n)
             {
             arr2[i+m]=arr1[i];
             i++;
             }
             arr2[m-i]=arr1[i];
          
         }
        System.out.println("After rotation");
        sc.nextLine();
        for(int i=0; i<n; i++){
            System.out.println(arr2[i]);
        }
    }
} */