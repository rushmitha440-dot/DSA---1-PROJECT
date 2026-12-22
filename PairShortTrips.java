import java.util.Arrays;
public class PairShortTrips {
public static void main(String[] args) {

    int[] distances = {2, 7, 4, 5, 3, 8};
    int target = 9;

    Arrays.sort(distances);

    int left = 0;
    int right = distances.length - 1;

    while (left < right) {

        int sum = distances[left] + distances[right];

        if (sum == target) {

            System.out.println("Pair found: "
                + distances[left] + " + "
                + distances[right] + " = " + target);

            return;

        } else if (sum < target) {

            left++;

        } else {

            right--;
        }
    }

    System.out.println("No pair found");
}
}

    

