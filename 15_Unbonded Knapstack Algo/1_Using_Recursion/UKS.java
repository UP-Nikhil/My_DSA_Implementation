

public class UKS {

    public static int UB_knapstac(int val[], int wt[], int W, int n) {
        if (W == 0 || n == 0)
            return 0;

        if (wt[n - 1] <= W) {

            // In unbounded knapstack when we teke (inckude) the val , then don't go (n-1)

            int skip = UB_knapstac(val, wt, W, n - 1);
            int take = val[n - 1] + UB_knapstac(val, wt, W - wt[n - 1], n);
            return Math.max(take, skip);
        } else {
            return UB_knapstac(val, wt, W, n - 1);
        }
    }

    public static void main(String[] args) {

        int val[] = { 6, 3, 7, 25 };
        int wt[] = { 2, 2, 8, 9 };
        int W = 20;
        int n = val.length;
    
        System.out.println(UB_knapstac(val, wt, W, n));
    }
}
