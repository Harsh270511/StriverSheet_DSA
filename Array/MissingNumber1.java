package Array;

public class MissingNumber1 {
  public static int missingNum(int[] arr, int n) {
    int[] hash = new int[n + 1];

    for (int i = 0; i < n; i++) {
      hash[arr[i]] = 1;
    }
    for (int i = 0; i < n; i++) {
      if (hash[i] == 0) {
        return i;
      }
    }
    return -1;
  }

  public static void main(String[] args) {
    int[] arr = { 0, 1, 2, 4 };
    int n = arr.length;
    int ans = missingNum(arr, n);
    System.out.println(ans);

  }
}
