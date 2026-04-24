
//max number of vowels in substring. and return the substring.
import java.util.*;
public class StringPractice {
    public static int countVowel(String a)
    {
        int count = 0;
        for(int i=0; i<a.length(); i++)
        {
            if(a.charAt(i)== 'a' || a.charAt(i)== 'e'|| a.charAt(i)== 'i' || a.charAt(i)== 'o' || a.charAt(i)== 'u')
            {
                count++;
            }
        }
        return count;
    }
    
    public static String findSubString(String s, int k)
    {
        char arr[] = s.toCharArray();
        int maxv = 0;
        int vow = 0;
        String str1 = "";
        String str2 = "";

        for(int i=0; i<= arr.length-k; i++)
        {
              str1 = s.substring(i, i+k);
              vow = countVowel(str1);
              if( vow > maxv)
              {
                maxv = vow;
                str2 = str1;
              }
        }
        return str2;
    }

    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The String- ");
        String b = sc.next();
        System.out.println("enter The length of substring- ");
        int k = sc.nextInt();
        String str3 = findSubString(b, k);
        System.out.println(str3);
        sc.close();
    }

}
