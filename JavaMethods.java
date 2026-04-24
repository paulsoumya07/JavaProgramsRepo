import java.util.Random;
public class JavaMethods{
      public static void main(String[] args) {
        Random rand = new Random();
        int x = rand.nextInt();
        int y = rand.nextInt(6)+1;

        System.out.println(x);
        System.out.println(y);
      }
}

