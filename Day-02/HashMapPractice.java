// Supplementary lesson example, reconstructed from Day 02.
import java.util.HashMap;

public class HashMapPractice {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(10, 100);
        map.put(20, 200);
        map.put(30, 300);
        System.out.println(map);
        System.out.println(map.get(20));
        System.out.println(map.containsKey(10));
        map.put(20, 500);
        map.remove(30);
        System.out.println(map.size());
        for (int key : map.keySet()) {
            System.out.println(key + ": " + map.get(key));
        }
    }
}
