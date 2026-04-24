import java.util.*;
public class Hashing {
    public static void main(String[] args) {
        
    
    //creation
    HashMap <String,Integer> map = new HashMap<>();

    //insertion
    map.put("India",120);
    map.put("china",150);
    map.put("Us",35);

    System.out.println(map);

    //Searching
    if(map.containsKey("Us"))
    {
        System.out.println("GAndu chele");
    }
    else
    {
        System.out.println("Lawra");
    }

    System.out.println(map.get("India"));//print the value of this key
    System.out.println(map.get("Uk"));//if the key doesnt exist

    //Iteration 1
    for(Map.Entry <String,Integer> e: map.entrySet())
    {
        System.out.println(e.getKey());
        System.out.println(e.getValue());
    }

    //Iteration 2
    Set <String> keys = map.keySet();
    for(String str: keys)
    {
        System.out.println(str+" "+ map.get(str));
    }

    //remove
    map.remove("Us");
    System.out.println(map);
 }
}
