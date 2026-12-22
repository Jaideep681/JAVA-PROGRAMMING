
import java.util.LinkedList;

public class Linkedlist {
    public static void main(String[] args) {
        //Creation of Linked List
        LinkedList<String> cars=new LinkedList<>();
        //Add elements
        cars.add("Volvo");
        cars.add("BMW");
        cars.addFirst("Tesla");
        cars.addLast("Ford");

        /*It just make a copy of cars having the same memory address (All changes would be same)
        LinkedList<String> allcars=cars; */
        // Using the Constructor (Independent Copy)
        LinkedList<String> allcars=new LinkedList<>(cars);
        /*Using the clone() Method
        LinkedList<String> allcars=(LinkedList<String>) cars.clone() */

        //Access elements
        System.out.println("First Car: "+cars.getFirst());
        System.out.println("Car at index 2: "+cars.get(2));
        System.out.println("All Cars:-\nCars Linked List: "+cars);
        //Remove elements
        cars.remove(2);
        System.out.println("Car after remove index 2: "+cars);
        cars.removeFirst();
        System.out.println("Car after remove first car: "+cars);
        cars.removeLast();
        System.out.println("Car after remove last car: "+cars);
        //Iteration of Linked List
        for(int i=0;i<allcars.size();i++){                                    //Can't use allcars.length
            System.out.println("At index "+i+" have "+allcars.get(i));
        }
    }
}
