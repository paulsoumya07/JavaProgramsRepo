import java.util.*;
public class ListArray {
    public static void main(String[] args)
    {
        ArrayList<String> list1 = new ArrayList<>();
        list1.add("Khanki");
        list1.add("Lawra");
        list1.add("GUD");
        list1.add("Podfatabo");

        ArrayList<String> list2 = new ArrayList<>();
        list2.add("gar");
        list2.add("suor");
        list2.add("Nunku");
        list2.add("Vagina");

        ArrayList<String> list3 = new ArrayList<>();
        list3.add("Khanki");
        list3.add("Lawra");
        list3.add("GUD");
        list3.add("Podfatabo");
        
        ArrayList<ArrayList<String>> list = new ArrayList<>();
        list.add(list1);
        list.add(list2);
        list.add(list3);
        System.out.println(list);
        System.out.println();
        
        //traversing the 2D array.
        for(int i=0; i<list.size(); i++)
        {
            for( int j=0; j< list.get(i).size(); j++)
            {
                System.out.println(list.get(i).get(j));
            }
        }
    }
}
