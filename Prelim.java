/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prelim;
import java.util.*;
/**
 *
 * @author NAILYN
 */
public class Prelim {

    /**
     * @param args the command line arguments
     */
    
       private int[] array;  // array to store elements
       private int size;     // keep track of current number of elements

    public Prelim(int capacity) {
        array = new int[capacity];
        size = 0;
    }

    // Adds a value to the end of the list
    public void add(int value) {
        if (size == array.length) {
            // Resize the array by doubling its size
            int[] newArray = new int[array.length * 2];
            System.arraycopy(array, 0, newArray, 0, array.length);
            array = newArray;
        }
        array[size] = value;
        size++;
    }

    // Removes and returns the first element; returns -1 if empty
    public int poll() {
        if (size == 0) {
            return -1;
        }
        int removed = array[0];
        System.arraycopy(array, 1, array, 0, size - 1);
        size--;
        return removed;
    }

    // Returns the first element without removing it; returns -1 if empty
    public int peek() {
        if (size == 0) {
            return -1;
        }
        return array[0];
    }

    // Removes and returns the last element; returns -1 if empty
    public int pop() {
        if (size == 0) {
            return -1;
        }
        int removed = array[size - 1];
        size--;
        return removed;
    }

    // Prints the current elements in the array
    public void printArray() {
        System.out.print("Array: ");
        for (int i = 0; i < size; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    // Main method to run the program
    public static void main(String[] args) {
        Prelim list = new Prelim(5);
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 5 elements: ");
        for (int i = 0; i < 5; i++) {
            while (true) {
                System.out.print("Enter element " + (i + 1) + ": ");
                if (sc.hasNextInt()) {
                    int value = sc.nextInt();
                    list.add(value);
                    list.printArray();
                    break;
                } else {
                    System.out.println("Invalid input, please enter a number: ");
                    sc.next(); // consume invalid input
                }
            }
        }

        System.out.println("Peek: " + list.peek());
        System.out.println("Poll: " + list.poll());
        list.printArray();

        System.out.println("Poll: " + list.poll());
        list.printArray();

        System.out.println("Peek: " + list.peek());
        list.printArray();

        System.out.println("Pop: " + list.pop());
        list.printArray();

        System.out.println("Pop: " + list.pop());
        list.printArray();

        System.out.println("Peek: " + list.peek());
        list.printArray();

        sc.close();
    }
}