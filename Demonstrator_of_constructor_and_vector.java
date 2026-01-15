package Assignment3;

import java.util.*;

public class Demonstrator_of_constructor_and_vector {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

       
        Vector<Integer> v1 = new Vector<>();          
        Vector<Integer> v2 = new Vector<>(10);        
        Vector<Integer> v3 = new Vector<>(10, 5);    
        Vector<Integer> v4 = new Vector<>(v1);       

        int choice;

        do {
            System.out.println("\n--- VECTOR MENU ---");
            System.out.println("1. Add element");
            System.out.println("2. Add element at index");
            System.out.println("3. Display elements");
            System.out.println("4. Remove element by index");
            System.out.println("5. Remove element by value");
            System.out.println("6. Get element");
            System.out.println("7. Set element");
            System.out.println("8. Check contains");
            System.out.println("9. Size of Vector");
            System.out.println("10. Check isEmpty");
            System.out.println("11. First element");
            System.out.println("12. Last element");
            System.out.println("13. Sort Vector");
            System.out.println("14. Clear Vector");
            System.out.println("15. Clone Vector");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter element: ");
                    v1.add(sc.nextInt());                  
                    break;

                case 2:
                    System.out.print("Enter index: ");
                    int idx = sc.nextInt();
                    System.out.print("Enter element: ");
                    v1.add(idx, sc.nextInt());             
                    break;

                case 3:
                    System.out.println("Vector elements: " + v1); 
                    break;

                case 4:
                    System.out.print("Enter index: ");
                    v1.remove(sc.nextInt());               
                    break;

                case 5:
                    System.out.print("Enter value: ");
                    v1.remove(Integer.valueOf(sc.nextInt()));
                    break;

                case 6:
                    System.out.print("Enter index: ");
                    System.out.println("Element: " + v1.get(sc.nextInt()));
                    break;

                case 7:
                    System.out.print("Enter index: ");
                    int i = sc.nextInt();
                    System.out.print("Enter new value: ");
                    v1.set(i, sc.nextInt());              
                    break;

                case 8:
                    System.out.print("Enter value: ");
                    System.out.println(v1.contains(sc.nextInt())); 
                    break;

                case 9:
                    System.out.println("Size: " + v1.size()); 
                    break;

                case 10:
                    System.out.println("Is Empty: " + v1.isEmpty()); 
                    break;

                case 11:
                    System.out.println("First Element: " + v1.firstElement()); 
                    break;

                case 12:
                    System.out.println("Last Element: " + v1.lastElement()); 
                    break;

                case 13:
                    Collections.sort(v1);                  
                    System.out.println("Vector Sorted");
                    break;

                case 14:
                    v1.clear();                            // clear()
                    System.out.println("Vector Cleared");
                    break;

                case 15:
                    Vector<Integer> cloneVector = (Vector<Integer>) v1.clone(); 
                    System.out.println("Cloned Vector: " + cloneVector);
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

