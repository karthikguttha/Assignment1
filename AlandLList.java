import java.util.*;


//    Create an ArrayList of integers, add 10 numbers, and print them using a for-each loop

        public class AlandLList {
        public static void main(String[] args) {
            ArrayList<Integer> numbers = new ArrayList<>();

            for (int i = 1; i <= 10; i++) {
                numbers.add(i);
            }

            // for - each loop
            for (int num : numbers) {
                System.out.println(num);
            }



//            Create a LinkedList of strings, add 5 names, and retrieve the 3rd element


                    LinkedList<String> names = new LinkedList<>();

                    names.add("Karthik");
                    names.add("Aarav");
                    names.add("Sita");
                    names.add("Ravi");
                    names.add("Meena");

                    System.out.println("3rd element: " + names.get(2));

//            Demonstrate the difference between size() and isEmpty() using an ArrayList


                    ArrayList<String> list = new ArrayList<>();

                    System.out.println("Is list empty? " + list.isEmpty());
                    System.out.println("Size of list: " + list.size());

                    list.add("Java");
                    list.add("Python");

                    System.out.println("Is list empty now? " + list.isEmpty());
                    System.out.println("Size of list after adding: " + list.size());



//            Write a program to check if an element exists in an ArrayList using contains()



                    ArrayList<String> fruits = new ArrayList<>();

                    fruits.add("Apple");
                    fruits.add("Banana");
                    fruits.add("Mango");

                    String search = "Banana";

                    if (fruits.contains(search)) {
                        System.out.println(search + " exists in the list.");
                    } else {
                        System.out.println(search + " does not exist in the list.");
                    }



//            Add elements to a LinkedList, then remove the first and last element


                    LinkedList<String> cities = new LinkedList<>();

                    cities.add("Delhi");
                    cities.add("Mumbai");
                    cities.add("Chennai");
                    cities.add("Kolkata");
                    cities.add("Bengaluru");

                    System.out.println("Original List: " + cities);

                    cities.removeFirst();
                    cities.removeLast();

                    System.out.println("After removing first and last: " + cities);
                }
            }








