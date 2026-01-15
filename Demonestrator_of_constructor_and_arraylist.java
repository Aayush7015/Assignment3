package Assignment3;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

import java.util.*;

public class Demonestrator_of_constructor_and_arraylist {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

    
        ArrayList<Integer> list1 = new ArrayList<>();        
        ArrayList<Integer> list2 = new ArrayList<>(10);     
        ArrayList<Integer> list3 = new ArrayList<>(list1);   

        int choice;

        do {
            System.out.println("\n--- ARRAYLIST MENU ---");
            System.out.println("1. Add element");
            System.out.println("2. Add element at index");
            System.out.println("3. Display elements");
            System.out.println("4. Remove element by index");
            System.out.println("5. Remove element by value");
            System.out.println("6. Get element");
            System.out.println("7. Set element");
            System.out.println("8. Check contains");
            System.out.println("9. Size of ArrayList");
            System.out.println("10. Check isEmpty");
            System.out.println("11. IndexOf element");
            System.out.println("12. LastIndexOf element");
            System.out.println("13. Sort ArrayList");
            System.out.println("14. Clear ArrayList");
            System.out.println("15. Clone ArrayList");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter element to add: ");
                    list1.add(sc.nextInt());            
                    break;

                case 2:
                    System.out.print("Enter index: ");
                    int idx = sc.nextInt();
                    System.out.print("Enter element: ");
                    list1.add(idx, sc.nextInt());       
                    break;

                case 3:
                    System.out.println("Elements: " + list1);   
                    break;

                case 4:
                    System.out.print("Enter index to remove: ");
                    list1.remove(sc.nextInt());        
                    break;

                case 5:
                    System.out.print("Enter value to remove: ");
                    list1.remove(Integer.valueOf(sc.nextInt())); 
                    break;

                case 6:
                    System.out.print("Enter index: ");
                    System.out.println("Element: " + list1.get(sc.nextInt())); 
                    break;

                case 7:
                    System.out.print("Enter index: ");
                    int i = sc.nextInt();
                    System.out.print("Enter new value: ");
                    list1.set(i, sc.nextInt());         
                    break;

                case 8:
                    System.out.print("Enter value to check: ");
                    System.out.println(list1.contains(sc.nextInt())); 
                    break;

                case 9:
                    System.out.println("Size: " + list1.size()); 
                    break;

                case 10:
                    System.out.println("Is Empty: " + list1.isEmpty()); 
                    break;

                case 11:
                    System.out.print("Enter value: ");
                    System.out.println("Index: " + list1.indexOf(sc.nextInt())); 
                    break;

                case 12:
                    System.out.print("Enter value: ");
                    System.out.println("Last Index: " + list1.lastIndexOf(sc.nextInt())); 
                    break;

                case 13:
                    Collections.sort(list1);            
                    System.out.println("Sorted List");
                    break;

                case 14:
                    list1.clear();                     
                    System.out.println("List cleared");
                    break;

                case 15:
                    ArrayList<Integer> cloneList = (ArrayList<Integer>) list1.clone(); 
                    System.out.println("Cloned List: " + cloneList);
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
