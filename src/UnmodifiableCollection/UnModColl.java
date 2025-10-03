package UnmodifiableCollection;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class UnModColl {

    public static Map<String,Integer> unmodifiableGrades(Map<String, Integer> inMap){
    return  Collections.unmodifiableMap(inMap);
    }

    public static void main() {

        //Mutable collection
        Map<String,Integer> mutCol = new HashMap<>();
        mutCol.put("Name1",23);
        mutCol.put("Name2",245);
        System.out.println("Мутабельная коллекция: " + mutCol);

        //Immutable collection
        Map<String,Integer> immutCol = Map.copyOf(mutCol);
        System.out.println("Иммутабельная коллекция: " + immutCol);
        try {
            immutCol.put("Name4",34);
        }
        catch (UnsupportedOperationException e) {
            System.out.println("Exception! Cannot edit immutable map!");
        }

        //Unmodifiable collection
        Map<String,Integer> roCol = unmodifiableGrades(mutCol);
        System.out.println("Неизменяемая коллекция: " + roCol);
        try {
            roCol.put("Name4",34);
        }
        catch (UnsupportedOperationException e) {
            System.out.println("Exception! Cannot edit read only map!");
        }
    }
}
