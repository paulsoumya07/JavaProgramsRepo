public class Main2 {
    public String Stringchallange(String str)
    {
        String newstr ="";
        int len = str.length();
        int count;
        for(int i=0; i<len; i++)
        {
            count = 1;
            while( i < len-1 && str.charAt(i)== str.charAt(i+1))
            {
                count++;
                i++;
            }
            newstr = newstr + str.charAt(i) + count;
        }
        return newstr;
    }
    public static void main(String[] args)
    {
        Main2 obj = new Main2();
        String a = "aaabbb";
        String b = obj.Stringchallange(a);
        System.out.println(b);
    }
}
