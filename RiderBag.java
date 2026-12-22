public class RiderBag {

    public static void main(String[] args) {

        int[] weights = {3, 4, 5, 7, 2};
        int capacity = 10;

        int n = weights.length;

        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {

            for (int w = 0; w <= capacity; w++) {

                if (weights[i - 1] <= w) {

                    dp[i][w] = Math.max(
                        dp[i - 1][w],
                        weights[i - 1] + dp[i - 1][w - weights[i - 1]]
                    );

                } else {

                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        System.out.println("Maximum weight: " +
                           dp[n][capacity]);
    }
}