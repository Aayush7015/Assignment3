package Assignment3;

import java.util.HashMap;
import java.util.Scanner;

public class Demonestrate_hashmap {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

  
        HashMap<Integer, String> map1 = new HashMap<>();            
        HashMap<Integer, String> map2 = new HashMap<>(20);          
        HashMap<Integer, String> map3 = new HashMap<>(20, 0.75f);   
        HashMap<Integer, String> map4 = new HashMap<>(map1);       

        int choice;

        do {
            System.out.println("\n--- HASHMAP MENU ---");
            System.out.println("1. Put key-value");
            System.out.println("2. Display HashMap");
            System.out.println("3. Get value by key");
            System.out.println("4. Remove by key");
            System.out.println("5. Check key exists");
            System.out.println("6. Check value exists");
            System.out.println("7. Size of HashMap");
            System.out.println("8. Check isEmpty");
            System.out.println("9. Replace value");
            System.out.println("10. Get all keys");
            System.out.println("11. Get all values");
            System.out.println("12. Entry set");
            System.out.println("13. Put if absent");
            System.out.println("14. Clear HashMap");
            System.out.println("15. Clone HashMap");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                  
                    System.out.print("Enter key: ");
                    int key = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter value: ");
                    String value = sc.nextLine();
                    map1.put(key, value);
                    break;

                case 2:
                   
                    System.out.println(map1);
                    break;

                case 3:
                   
                    System.out.print("Enter key: ");
                    System.out.println(map1.get(sc.nextInt()));
                    break;

                case 4:
                    
                    System.out.print("Enter key: ");
                    map1.remove(sc.nextInt());
                    break;

                case 5:
                 
                    System.out.print("Enter key: ");
                    System.out.println(map1.containsKey(sc.nextInt()));
                    break;

                case 6:
                    
                    sc.nextLine();
                    System.out.print("Enter value: ");
                    System.out.println(map1.containsValue(sc.nextLine()));
                    break;

                case 7:
                
                    System.out.println("Size: " + map1.size());
                    break;

                case 8:
                
                    System.out.println(map1.isEmpty());
                    break;

                case 9:
                    
                    System.out.print("Enter key: ");
                    int k = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter new value: ");
                    map1.replace(k, sc.nextLine());
                    break;

                case 10:
                   
                    System.out.println(map1.keySet());
                    break;

                case 11:
                   
                    System.out.println(map1.values());
                    break;

                case 12:
                  
                    System.out.println(map1.entrySet());
                    break;

                case 13:
                    
                    System.out.print("Enter key: ");
                    int pk = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter value: ");
                    map1.putIfAbsent(pk, sc.nextLine());
                    break;

                case 14:
                    
                    map1.clear();
                    System.out.println("HashMap Cleared");
                    break;

                case 15:
                   
                    HashMap<Integer, String> cloneMap = (HashMap<Integer, String>) map1.clone();
                    System.out.println("Cloned HashMap: " + cloneMap);
                    break;

                case 0:
                    System.out.println("Program Ended");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 0);

        sc.close();
    }
}
