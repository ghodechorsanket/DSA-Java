import java.util.HashMap;

public class FrequencyCount {
    static void frequencyCount(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if (map.containsKey(arr[i])) {
                int count = map.get(arr[i]);
                count++;
                map.put(arr[i], count);
            } else {
                map.put(arr[i], 1);
            }
        }
        System.out.println(map);
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 10, 30, 10, 20};
        frequencyCount(arr);
    }
}
