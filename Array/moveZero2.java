package Array;

public class moveZero2 {
  public static int[] movingZeroes(int[] arr, int n) {
    int i = 0;
    for (int j = 0; j < n; j++) {
      if (arr[j] != 0) {
        arr[i] = arr[j];
        i++;
      }
    }

    for (int k = i; k < n; k++) {
      arr[k] = 0;
    }
    return arr;
  }

  public static void main(String[] args) {
    int[] arr = { 1, 2, 6, 3, 0, 3, 0, 0 };
    int n = arr.length;
    movingZeroes(arr, n);
    for (int val : arr) {
      System.out.print(val + " ");
    }
  }
}
