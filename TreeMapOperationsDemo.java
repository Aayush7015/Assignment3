package Assignment3;

import java.util.Comparator;
import java.util.TreeMap;

public class TreeMapOperationsDemo {

    public static void main(String[] args) {

        TreeMap<Integer, String> studentMap = new TreeMap<>();                 

        studentMap.put(101, "Aayush");
        studentMap.put(103, "Rohan");
        studentMap.put(102, "Neha");

        TreeMap<Integer, String> copyMap = new TreeMap<>(studentMap);          

        TreeMap<Integer, String> reverseMap =
                new TreeMap<>(Comparator.reverseOrder());                      

        reverseMap.putAll(studentMap);

        studentMap.put(104, "Pooja");                 
        studentMap.get(102);                          
        studentMap.remove(103);                       
        studentMap.containsKey(101);                 
        studentMap.containsValue("Aayush");           
        studentMap.size();                           
        studentMap.isEmpty();                        
        studentMap.firstKey();                       
        studentMap.lastKey();                        
        studentMap.headMap(103);                      
        studentMap.tailMap(102);                     
        studentMap.subMap(101, 104);                 
        studentMap.keySet();                         
        studentMap.values();                          
        studentMap.entrySet();                        

        studentMap.clear();
        System.out.println("TreeMap (Original) : " + studentMap);
        System.out.println("TreeMap (Copied)   : " + copyMap);
        System.out.println("TreeMap (Reverse)  : " + reverseMap);
    }
}

