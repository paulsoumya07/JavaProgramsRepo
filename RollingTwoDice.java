import java.util.Random;
public class RollingTwoDice {
    public static void simulation(int rolls)
    {
        Random ra = new Random();
        int counts[] = new int[13];
        for(int i=0; i<rolls; i++)
        {
            int d1 = ra.nextInt(6)+1;
            int d2 = ra.nextInt(6)+1;
            counts[d1 + d2]++;
        }
        for(int k=0; k<13; k++)
        {
            System.out.println(k+"s=\t"+counts[k]);
        }
    }
    public static void main(String[] args) {
        int rolls = 500;
        RollingTwoDice.simulation(rolls);
    }
}
