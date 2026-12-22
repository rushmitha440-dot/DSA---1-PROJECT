import java.util.*;
public class DuplicateOrders {
public static void main(String[] args) {

    int[] orders = {41, 42, 43, 42, 44, 45, 41};

    HashSet<Integer> seen = new HashSet<>();
    HashSet<Integer> repeated = new HashSet<>();

    int firstRepeat = -1;

    for (int id : orders) {

        if (seen.contains(id)) {

            if (firstRepeat == -1) {
                firstRepeat = id;
            }

            repeated.add(id);

        } else {
            seen.add(id);
        }
    }

    System.out.println("Repeated IDs: " + repeated.size());
    System.out.println("Distinct IDs: " + seen.size());
    System.out.println("First repeated ID: " + firstRepeat);
}
}