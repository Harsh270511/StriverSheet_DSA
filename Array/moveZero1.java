package Array;

public class moveZero1 {
  public static int[] movingZeroes(int[] arr, int n) {
    int temp[] = new int[n];
    int idx = 0;

    for (int i = 0; i < n; i++) {
      if (arr[i] != 0) {
        temp[idx] = arr[i];
        idx++;
      }
    }
    for (int i = 0; i < temp.length; i++) {
      arr[i] = temp[i];
    }

    return arr;
  }

  public static void main(String[] args) {
    int[] arr = { 1, 2, 0, 0, 2, 3 };
    int n = arr.length;
    movingZeroes(arr, n);
    for (int val : arr) {
      System.out.print(val + " ");
    }
  }
}
