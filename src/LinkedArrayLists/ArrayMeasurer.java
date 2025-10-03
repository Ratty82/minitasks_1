package LinkedArrayLists;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ArrayMeasurer {

    public static void main() {

        List<Integer> Array = new ArrayList<>();
        List<Integer> Linked = new LinkedList<>();

        //measuring arraylist
        long start = System.nanoTime();
        for (int i = 1; i <= 10000; i++) {
            Array.add(i);
        }
        long meaArray = System.nanoTime() - start;

        //measuring linkedlist
        long start2 = System.nanoTime();
        for (int j = 1; j <= 10000; j++) {
            Linked.add(j);
        }
        long meaLinked = System.nanoTime() - start2;

        System.out.println("Array time: " + meaArray);
        System.out.println("Linked time: " + meaLinked);
    }



}
