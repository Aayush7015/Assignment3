package Assignment3;

import java.util.Hashtable;
import java.util.Map;

public class HashtableOperationsDemo {

    public static void main(String[] args) {

       

        Hashtable<Integer, String> empTable = new Hashtable<>();            

        empTable.put(1, "Aayush");
        empTable.put(2, "Rohit");
        empTable.put(3, "Neha");

        Hashtable<Integer, String> copyTable = new Hashtable<>(empTable);   

        Hashtable<Integer, String> capacityTable =
                new Hashtable<>(20);                                       

        Hashtable<Integer, String> capacityLoadTable =
                new Hashtable<>(20, 0.75f);                              

        // ---------- Hashtable Methods ----------

        empTable.put(4, "Pooja");              
        empTable.get(2);                        
        empTable.remove(3);                     
        empTable.containsKey(1);               
        empTable.containsValue("Aayush");  
        empTable.size();                       
        empTable.isEmpty();                     
        empTable.keySet();                     
        empTable.values();                    
        empTable.entrySet();                    
        empTable.replace(2, "Rohit Sharma");    
        empTable.putIfAbsent(5, "Kiran");       
        empTable.hashCode();                    
        empTable.equals(copyTable);            

     
        empTable.forEach((k, v) -> {
            System.out.println(k + " = " + v);
        });

     
        empTable.clear();

       

        System.out.println("Hashtable (Original)  : " + empTable);
        System.out.println("Hashtable (Copied)    : " + copyTable);
        System.out.println("Hashtable (Capacity)  : " + capacityTable);
        System.out.println("Hashtable (Cap+Load)  : " + capacityLoadTable);
    }
}

