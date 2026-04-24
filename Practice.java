/* class Practice {
    public static void main(String[] args){
        int[] nums = {11,15,2,7};
        int target = 9;
        int sum = 0;

        for(int i=0; i<=3; i++)
        {
           for(int j=i+1; j<4; j++)
           {
               sum = nums[i] + nums[j];
               if(sum == target)
               {
                System.out.println(i);
                System.out.println(j);
               }
           }
        }

    }
} */

/* import java.lang.Math;
import java.util.Scanner;
class Practice{
    int temp, temp1;
    int count=0;
    int sum = 0;
    int a;
    public int palindrome(int x){
        temp = x;
        temp1 = x;
        while(temp!=0)
        {
            temp = temp/10;
            count++;
        }
        //count is the number of digits.
        while(temp1!=0)
        {
            a = temp1 % 10;
            temp1 = temp1/10;
            sum = sum + a * (int) Math.pow(10, (count - 1));
            count--;
        }
            return sum;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Practice obj = new Practice();
        int num;
        System.out.println("Enter The number: ");
        num = sc.nextInt();

        int result = obj.palindrome(num);
        if( result ==  num)
        {
            System.out.println("it is palindrome number");
        }
        else
        {
            System.out.println("it is not a palindrome number");
        }
        

    }
} */

/* import java.util.Scanner;
import java.lang.Math;
class Practice{
    int temp, temp1, count;
    int sum = 0;
    int a;
    public int Armstrong(int x)
    {
        temp = x;
        temp1 = x;
        while(temp != 0)
        {
            temp = temp/10;
            count++;
        }
        System.out.println("Number of digit is: "+count);
        while(temp1 != 0)
        {
            a = temp1 % 10;
            temp1 = temp1 / 10;
            sum = sum + (int)Math.pow(a, count);
        }
        return sum;
    }
    public static void main(String[] args)
    {
        Practice obj = new Practice();
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.println("Enter The Number: ");
        num = sc.nextInt();
        int result = obj.Armstrong(num);
        if( result == num )
        {
            System.out.println("it is an armstrong number: ");
        }
        else{
            System.out.println("it is not an armstrong number: ");
        }
    }
} */

/* import java.util.Scanner;
class Practice{
    int temp, a;
    int sum = 0;
    int fact = 1;
    public int krishna(int x)
    {
        temp = x;
        while(temp !=0 )
        {
            a = temp % 10;
            temp = temp / 10;

            for(int i = 1; i<=a; i++)
            {
                fact = fact * i;
            }
             sum = sum + fact;
        }
        return sum;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Practice obj = new Practice();
        System.out.println("Enter The number: ");
        int num = sc.nextInt();
        int result = obj.krishna(num);

        if(result == num)
        {
           System.out.println("it is a krishamurti number. ");
        }
        else{
            System.out.println("it is not a krishnamurti number. ");
        }
    }
}  */

//fibonacci series
/* import java.util.*;
public class Practice{
    int a = 0;
    int b = 1;
    int sum = 0;
    public void fibo(int x)
    {
        System.out.print(a+" "+b);
          for(int i=1; i<=x; i++)
          {
              sum = a + b;
              System.out.print(" "+sum);
              a = b;
              b = sum;
              
          }
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Practice obj = new Practice();
        System.out.println("Enter The nth term for fibonacci series: ");
        int n = sc.nextInt();
        System.out.println("Fibonacci series is: \n");
        obj.fibo(n);
    }
} */

//GCD and lcm of two number 
/* import java.util.*;
public class Practice{
    int temp, GCD = 0;
    public int gcd(int x, int y)
    {
        while( y!=0)
        {
           temp = y;
           y = x % y;
           x = temp;
        }
        GCD = x;
        return GCD;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Practice obj = new Practice();
        int lcm;
        System.out.println("Enter two numbers: ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        System.out.println("GCD of two number is: ");
        int result = obj.gcd(num1,num2);
        System.out.println(result);
        System.out.println("LCM of same two number is: ");
        lcm = (num1 * num2)/result;
        System.out.println(lcm);
    }
} */

//binary to decimal.
/* import java.util.*;
public class Practice{
    int temp;
    int sum = 0;
    int pow;
    int count = 0;
    int a;
    public int Decmal(int n)
    {
        //count is the number of digits.
        int k=0;
        while(n != 0)
        {
          pow = 1;
          a = n%10;
          for(int i=1; i<=k; i++)
          {
            pow = pow * 2;
          }
          sum = sum + a * pow;
          n = n/10;
          k++;
        }
        return sum;
    }
    public static void main(String[] args)
    {
        Practice obj = new Practice();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a binary number:  ");
        int x = sc.nextInt();
        int result = obj.Decmal(x);
        System.out.println("Decimal value is: "+result);
        sc.close();
    }
} */


/* import java.util.*;
public class Practice {
    public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the day:");
       String day = sc.next();
       System.out.println("Enter the number:");
       int n = sc.nextInt();
       if(day=="mon"){
           System.out.println(1+(n-6)/7);
       }
       if(day=="tue"){
           System.out.println(1+(n-5)/7);
       }
       if(day=="wed"){
           System.out.println(1+(n-4)/7);
       }
       if(day=="thur"){
           System.out.println(1+(n-3)/7);
       }
       if(day=="fri"){
           System.out.println(1+(n-2)/7);
       }
       if(day=="sat"){
           System.out.println(1+(n-1)/7);
       }
       if(day=="sun"){
           System.out.println(1+n/7);
    }
    sc.close();
 }
} */


/* import java.util.Scanner;
public class Practice{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println(str);
        sc.close();
    }
} */

