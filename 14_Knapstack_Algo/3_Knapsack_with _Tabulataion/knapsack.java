public class knapsack{public int knapsack(int W, int val[], int wt[]) {

    int n = wt.length;

    int dp[][] = new int[n + 1][W + 1];

    for (int i = 1; i <= n; i++) {

        for (int w = 1; w <= W; w++) {

            if (wt[i - 1] <= w) {

                int include = val[i - 1] + dp[i - 1][w - wt[i - 1]];

                int exclude = dp[i - 1][w];

                dp[i][w] = Math.max(include, exclude);

            } else {

                dp[i][w] = dp[i - 1][w];
            }
        }
    }

    return dp[n][W];
}
    public static void main(String[] args) {
        
    }
}