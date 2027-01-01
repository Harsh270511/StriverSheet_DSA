package Array;

public class Intersection2 {
  public static void main(String[] args) {
    int[] arr1 = { 1, 2, 2, 3, 3, 4, 5, 6 };
    int[] arr2 = { 2, 3, 3, 5, 6, 6, 7 };
    int n = arr1.length;
    int m = arr2.length;

    int i = 0;
    int j = 0;
    int idx = 0;
    int[] ans = new int[n];
    while (i < n && j < m) {
      if (arr1[i] < arr2[j]) {
        i++;
      } else if (arr1[i] > arr2[j]) {
        j++;
      } else {
        ans[idx] = arr1[i];
        idx++;
        i++;
        j++;
      }
    }
    for (int k= 0; k < idx; k++) {
      System.out.print(ans[k] + " ");
    }
  }

}
