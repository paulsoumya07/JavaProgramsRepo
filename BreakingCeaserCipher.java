import java.util.*;
public class BreakingCeaserCipher {
    public static String encrypt(String input, int key)
    {
           StringBuilder encrypted = new StringBuilder(input);
           String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
           String shifted = alphabet.substring(key) + alphabet.substring(0,key);

           for(int i=0; i<encrypted.length(); i++)
           {
               char ch = encrypted.charAt(i);
               int idx = alphabet.indexOf(ch);

               if(idx != -1)
               {
                  char enchar = shifted.charAt(idx);
                  encrypted.setCharAt(i,enchar);
               }
           }

           return encrypted.toString();
    }
    
    public static int[] countletters(String str)
    {
        String alpha = "abcdefghijklmnopqrstuvwxyz";
        int arr[] = new int[26];
        for(int i=0; i<str.length(); i++)
        {
            char ch = Character.toLowerCase(str.charAt(i));
            int idx = alpha.indexOf(ch);
            if(idx != -1)
            {
                arr[idx]++;
            }
        }
        return arr;
    }

    public static int countfreq(int array[])
    {
        int maxdex = 0;
        int len = array.length;
        for(int i=0; i<len; i++)
        {
            if(array[i]>array[maxdex])
            {
                maxdex = i;
            }
        }
        return maxdex;
    }
    
    public static String decrypt(String str1)
    {
        int freq[] = countletters(str1);
        int dex = countfreq(freq);
        int dkey = dex - 4;
        if(dex < 4)
        {
           dkey = 26 -(4 - dex);
        }
        return encrypt(str1, dkey);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the string you want to encrypt: ");
        String str = sc.nextLine();
        System.out.println("Decrypted string is: ");
        String a = decrypt(str);
        System.out.println(a);
        sc.close();
    }   
}
