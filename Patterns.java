/* import java.util.Scanner;
public class Patterns {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n;
        n = sc.nextInt();
        for(int i=1; i<=n; i++)
        {
            for(int j=1; j<=i; j++)
            {
                System.out.print(j);
            }
            System.out.println();
        }
    }
    
} */

/* import java.util.Scanner;
public class Patterns{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Enter the number of rows: ");
        n = sc.nextInt();
        int temp = 1;
        for(int i=1; i<=n; i++)
        {
            for(int j=1; j<=i; j++)
            {
                System.out.print(" "+temp);
                temp++;
            }
            System.out.println();
        }

    }
}
 */

/* import java.util.Scanner;
public class Patterns{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Enter the number of rows: ");
        n = sc.nextInt();
        for(int i=n; i>=1; i--)
        {
            for(int j=1; j<=i; j++)
            {
                System.out.print(" "+j);
            }
            System.out.println();
        }
    }
} */

import java.util.Scanner;
public class Patterns{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Enter the number of rows: ");
        n = sc.nextInt();
        int i,j,k;
        int temp;
        int a;
        temp = 5;
        for(i=1; i<=n; i++)
        {
            for(j=1; j<=1; j++)
            {
                System.out.print(temp);
                temp--;
            }
            a = temp;
            for(k=1; k<=i-1; k++)
            {
                System.out.print(a);
                a++;
            }
            System.out.println();
        }
    }
}