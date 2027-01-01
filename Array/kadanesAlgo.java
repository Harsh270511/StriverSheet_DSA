//this is the solution to print the maximum subarray sum and also print the elements of subarray which form maximum sum
package Array;

public class kadanesAlgo {
  public static int kdAlgo(int[] arr, int n) {
    int maxi = Integer.MIN_VALUE;
    int sum = 0;
    int ansStart = -1;
    int start = 0;
    int ansEnd = -1;

    for (int i = 0; i < n; i++) {
      if (sum == 0) {
        start = i;
      }
      sum += arr[i];

      if (sum > maxi) {
        maxi = sum;
        ansStart = start;
        ansEnd = i;
      }
      if (sum < 0) {
        sum = 0;
      }
    }
    for (int i = ansStart; i <= ansEnd; i++) {
      System.out.print(arr[i] + " ");
    }
    return maxi;
  }

  public static void main(String[] args) {
    int[] arr = { -2, -3, 4, -1, -2, 1, 5, -3 };
    int n = arr.length;
    int ans = kdAlgo(arr, n);
    System.out.println();
    System.out.println(ans);
  }
}
