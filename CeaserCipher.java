import java.util.*;
public class CeaserCipher {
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

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the string you want to encrypt: ");
        String str = sc.nextLine();
        System.out.println("Enter the key: ");
        int n = sc.nextInt();
        
        String result = CeaserCipher.encrypt(str, n);
        System.out.println("Encrypted String is: ");
        System.out.println(result);
        System.out.println("Decrypted String is: ");
        String decrypt = encrypt(result, 26-n);
        System.out.println(decrypt);
        sc.close();
    }
}
