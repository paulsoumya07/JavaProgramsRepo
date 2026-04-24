//question 1.
/* import java.util.*;
public class Buchi{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String str;
        System.out.println("Enter a String: ");
        str = sc.nextLine();
        int len = str.length();
        String wd1="", wd2="";
        char ch;
        for(int i=0; i<len; i++)
        {
            ch = str.charAt(i);
            if(ch!=' ')
            {
               wd1 = wd1 + ch;
            }
            else
            {
                break;
            }
        }
        System.out.println("First word is: "+wd1);
        //now we have to determine the last index of ' '.
        int sp = str.lastIndexOf(' ');
        wd2 = wd2 + str.substring(sp+1);
        //wd2 is the last word
        System.out.println("Last word is: "+wd2);
    }
} */

//question 2
/* import java.util.*;
public class Buchi{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter THe string: ");
        String str = sc.nextLine();
        int len = str.length();
        char ch;
        for(int i=0; i<len; i++)
        {
            ch = str.charAt(i);
            if(ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U')
            {
                str = str.replace(ch,'*');
            }
        }
        System.out.println("New String is: "+str);
    }
} */

//question 3
/* import java.util.*;
public class Buchi{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a word: ");
        String wd = sc.nextLine();
        wd = wd.toUpperCase();
        System.out.println(wd);
        int len = wd.length();
        char max = wd.charAt(0);
        char min = wd.charAt(0);
        char ch;
        for(int i=0; i<len; i++)
        {
            ch = wd.charAt(i);
            if(ch > max)
            {
                max = ch;
            }
        }
        int value1 = max;
        System.out.println(max+" has the largest Ascii value and it is "+value1);
        for(int i=0; i<len; i++)
        {
            ch = wd.charAt(i);
            if(ch < min)
            {
                min = ch;
            }
        }
        int value2 = min;
        System.out.println(min+" has the smallest Ascii value and it is "+value2);
    }
} */

//question 6
 /* import java.util.*;
public class Buchi{
    int value = 0;
    public int sum(int n)
    { 
        int a;
        while(n!=0)
        {
            a = n%10;
            n = n/10;
            value = value + a;
        }
        return value;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The number: ");
        int x = sc.nextInt();
        Buchi obj = new Buchi();
        int result = obj.sum(x);
        System.out.println("Sum of the digit of the number is: "+result);
    }
} */

//question 6
/* import java.util.*;
public class Buchi{
    int count = 0;
    int a;
    public int countEvenDigits(int n)
    {
        while(n!=0)
        {
            a = n%10;
            if(a%2 == 0)
            {
                count++;
            }
            n = n/10;
        }
        return count;
    }
    public static void main(String[] args)
    {
        Scanner sc =  new Scanner(System.in);
        System.out.println("Enter the number: ");
        int x = sc.nextInt();
        Buchi obj = new Buchi();
        int result = obj.countEvenDigits(x);
        System.out.println("number of even number is: "+result);
    }
} */

//question 7
/* import java.util.*;
public class Buchi{
    int count = 0;
    int len;
    char ch;
    public int countVowels(String n)
    {
        len = n.length();
        for(int i=0; i<len; i++)
        {
            ch = n.charAt(i);
            if(ch=='A' || ch=='E' || ch=='I' || ch=='I' || ch=='U')
            {
                count++;
            }
        }
        return count++;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Buchi obj = new Buchi();
        System.out.println("Enter The : ");
        String str = sc.nextLine();
        int result = obj.countVowels(str);
        System.out.println("Number of vowels are: "+result);

    }
} */

//question 7
/* import java.util.*;
public class Buchi{
    public String upCase(String n)
    {
        n = n.toUpperCase();
        return n;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Buchi obj = new Buchi();
        System.out.println("Enter The String: ");
        String str = sc.nextLine();
        String newstr = obj.upCase(str);
        System.out.println("New String is: "+newstr);
    }

} */

//question 7
/* import java.util.*;
public class Buchi{
    public String lpCase(String n)
    {
        n = n.toLowerCase();
        return n;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Buchi obj = new Buchi();
        System.out.println("Enter The String: ");
        String str = sc.nextLine();
        String newstr = obj.lpCase(str);
        System.out.println("New String is: "+newstr);
    }

} */

//question 8
/* import java.util.*;
public class Buchi{
    int value=0;
    public int sum(int n)
    {
        int k = 2;
         for(int i=1; i<=n; i++)
         {
            value = value + k;
            k = k+2;
         }
         return value;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the terms: ");
        int x = sc.nextInt();
        Buchi obj = new Buchi();
        int result = obj.sum(x);
        System.out.println("Sum is: "+result);
    }
} */

//question 8
/* import java.util.*;
public class Buchi{
    int value=0;
    public int sum(int n)
    {
        int k = 1;
         for(int i=1; i<=n; i++)
         {
            value = value + k;
            k = k+2;
         }
         return value;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the terms: ");
        int x = sc.nextInt();
        Buchi obj = new Buchi();
        int result = obj.sum(x);
        System.out.println("Sum is: "+result);
    }
} */

//question 8
/* import java.util.*;
public class Buchi{
    Scanner sc = new Scanner(System.in);
    int value=0;
    public int sum(int n)
    {
        System.out.println("Enter the value of a: ");
        int a = sc.nextInt();
        int k = 1;
         for(int i=1; i<=n; i++)
         {
            value = value + (a + k);
            k++;
         }
         return value;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the terms: ");
        int x = sc.nextInt();
        Buchi obj = new Buchi();
        int result = obj.sum(x);
        System.out.println("Sum is: "+result);
    }
} */

//question 9
/* import java.util.*;
public class Buchi{
    Scanner sc = new Scanner(System.in);
    int len;
    char ch1;
    int count=0;
    public void check(String str, char ch)
    {
        len = str.length();
        for(int i=0; i<len; i++)
        {
            ch1 = str.charAt(i);
            if(ch == ch1)
            {
                count++;
            }
        }
    }
    public void check(){
        System.out.println(count);
    }
    public static void main(String[] args)
    {
         Buchi obj = new Buchi();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The string: ");
        String n = sc.nextLine();
        System.out.println("Enter the Character: ");
        char ch = sc.next().charAt(0);
        obj.check(n,ch);
        obj.check();

    }
} */

//question 9
/* import java.util.Scanner;
public class Buchi{
    char ch;
    String wd="";
    int len, len1;
    public void check(String s)
    {
        s = s.toLowerCase();
        len = s.length();
        for(int i=0; i<len; i++)
        {
            ch = s.charAt(i);
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')
            {
                wd = wd + ch;
            }
        }
        if(wd=="")
        {
            System.out.println("no vowels.");
        }
    }
    void check()
    {
       len1 = wd.length();
       for(int i=0; i<len1; i++)
       {
           System.out.println(wd.charAt(i));
       }
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Buchi obj =new Buchi();
        System.out.println("Enter The string: ");
        String str = sc.nextLine();
        obj.check(str);
        obj.check();
    }
} */

//question 10
/* import java.util.Scanner;
public class Buchi{
    int volume;
    public void vol(int s)
    {
        volume = s*s*s;
    }
    void vol()
    {
        System.out.println("volume is: "+volume);
    }
    public static void main(String[] args)
    {
        Buchi obj = new Buchi();
        Scanner sc =  new Scanner(System.in);
        System.out.println("Enter The number: ");
        int a = sc.nextInt();
        obj.vol(a);
        obj.vol();
    }
} */

//question 10
/* import java.util.Scanner;
public class Buchi{
    int volume;
    public void vol(int r)
    {
        volume = (4/3)*(22/7)*r*r*r;
    }
    void vol()
    {
        System.out.println("volume of sphere is: "+volume);
    }
    public static void main(String[] args)
    {
        Buchi obj = new Buchi();
        Scanner sc =  new Scanner(System.in);
        System.out.println("Enter The number: ");
        int a = sc.nextInt();
        obj.vol(a);
        obj.vol();
    }
} */

//question 10
/* import java.util.Scanner;
public class Buchi{
    int volume;
    public void vol(int l, int b, int h)
    {
        volume = l * b * h;
    }
    void vol()
    {
        System.out.println("volume of sphere is: "+volume);
    }
    public static void main(String[] args)
    {
        Buchi obj = new Buchi();
        Scanner sc =  new Scanner(System.in);
        System.out.println("Enter The length: ");
        int a = sc.nextInt();
        System.out.println("Enter The Breadth: ");
        int b = sc.nextInt();
        System.out.println("Enter The Height: ");
        int c = sc.nextInt();
        obj.vol(a, b, c);
        obj.vol();
    }
} */

// every letter of the string to uppercase.
/* import java.util.Scanner;
public class Buchi{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String str;
        String newstr="";
        System.out.println("Enter THe string: ");
        str = sc.nextLine();
        str = " " + str;
        int len = str.length();
        char ch;
        for(int i=0; i<len; )
        {
            ch = str.charAt(i);
            if(ch == ' ')
            {
                newstr = newstr +' ' + Character.toUpperCase(str.charAt(i + 1));
                i = i + 2;
            }
            else{
                newstr = newstr + ch;
                i++;
            }
        }
        System.out.println(" THe string is: "+newstr);
    }
} */

//reverse each word in a string
/* import java.util.Scanner;
public class Buchi{
    public int lis(int arr[], int n)
    {
        int lis[] = new int[n];
        int i, j, max = 0;
 
        
        for (i = 0; i < n; i++)
            lis[i] = 1;
 
        
        for (i = 1; i < n; i++)
            for (j = 0; j < i; j++)
                if (arr[i] > arr[j] && lis[i] < lis[j] + 1)
                    lis[i] = lis[j] + 1;
 
        
        for (i = 0; i < n; i++)
            if (max < lis[i])
                max = lis[i];
 
        return max;
    }
	public static void main(String args[]) {
		Buchi obj = new Buchi();
		int arr[] = {10, 22, 9, 33, 21, 50, 41, 60, 80};
		int n = 9;
		System.out.println(obj.lis(arr, n));
	}
} */

//check if there are atleast 10 distinct character or not.
/* import java.util.Scanner;
public class Buchi{
    public boolean StringChallange(String str)
    {
        int count = 1;
        int len = str.length();
        for(int i=0; i<len-1; i++)
        {
            if(str.charAt(i)!=str.charAt(i+1))
            {
                count++;
            }
        }
        if(count<=10)
        {
            return false;
        }
        else{
            return true;
        }
    }
    public static void main(String args[]) {
		Buchi obj = new Buchi();
		String s = "eeeemmmmmmmm10000";
		System.out.println(obj.StringChallange(s));
	}
} */

