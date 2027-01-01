package Array;

public class rotateByK2 {
  public static void reverse(int[] arr, int low, int high) {
    while (low < high) {
      int temp = arr[low];
      arr[low] = arr[high];
      arr[high] = temp;
      low++;
      high--;
    }
  }

  public static void reverseKArray(int[] arr, int n, int k) {
    k = k % n;
    if (k == 0) {
      return;
    }
    reverse(arr, 0, k - 1);
    reverse(arr, k, n - 1);
    reverse(arr, 0, n - 1);

    for (int val : arr) {
      System.out.print(val + " ");
    }

  }

  public static void main(String[] args) {
    int[] arr = { 1, 2, 3, 4, 5, 6, 7 };
    int n = arr.length;
    int k = 3;
    reverseKArray(arr, n, k);
  }
}
