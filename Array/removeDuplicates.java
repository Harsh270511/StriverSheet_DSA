package Array;

import java.util.HashSet;

public class removeDuplicates {
  public static int removeFxn(int[] arr, int n) {
    HashSet<Integer> hs = new HashSet<>();

    for (int i = 0; i < n; i++) {
      hs.add(arr[i]);
    }
    int cnt = 0;
    for (int val : hs) {
      System.out.print(val+" ");
      cnt++;
    }

    return cnt;
  }

  public static void main(String[] args) {
    int[] arr = { 1, 2, 2, 2, 3, 3};
    int n = arr.length;
    int val = removeFxn(arr, n);
    System.out.println(val);
  }
}
