
import java.util.HashMap;

public class HashMapOperations {
    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();

        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "C++");

        System.out.println("HashMap: " + map);

        System.out.println("Value: " + map.get(1));

        map.remove(2);

        System.out.println("After Remove: " + map);

        System.out.println("Contains Key 3: "
                           + map.containsKey(3));
    }
}
