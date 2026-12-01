
public class UKS {
    public static int UB_knapstac_Tab(int val[], int wt[], int W, int n) {

        int dp[][] = new int[n + 1][W + 1];

        // Initialization
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= W; j++) {
                if (i == 0 || j == 0)
                    dp[i][j] = 0;
            }
        }

        // Choice
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= W; j++) {

                if (wt[i - 1] <= j) {

                    // Take: same row use karenge
                    int take = val[i - 1] + dp[i][j - wt[i - 1]];
                    // Skip
                    int skip = dp[i - 1][j];

                    dp[i][j] = Math.max(take, skip);

                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }

        return dp[n][W];
    }

    public static void main(String[] args) {
        int val[] = { 6, 3, 7, 25 };
        int wt[] = { 2, 2, 8, 9 };
        int W = 20;
        int n = val.length;
         

        System.out.println(UB_knapstac_Tab(val, wt, W, n));
    }
}
