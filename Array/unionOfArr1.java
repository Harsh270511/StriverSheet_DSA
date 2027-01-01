package Array;

import java.util.HashSet;

public class unionOfArr1 {
  public static void main(String[] args) {
    int[] arr1 = { 1, 1, 2, 3, 4, 6 };
    int[] arr2 = { 1, 5, 8, 9 };

    HashSet<Integer> hs = new HashSet<>();
    for (int i = 0; i < arr1.length; i++) {
      hs.add(arr1[i]);
    }
    for (int i = 0; i < arr2.length; i++) {
      hs.add(arr2[i]);
    }

    for (int val : hs) {
      System.out.print(val + " ");
    }
  }
}
