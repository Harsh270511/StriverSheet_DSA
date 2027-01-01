package Array;

public class Intersection1 {
  public static void main(String[] args) {
    int[] arr1 = { 1, 2, 2, 3, 3, 4, 5, 6 };
    int[] arr2 = { 2, 3, 3, 5, 6, 6, 7 };
    int n = arr1.length;
    int m = arr2.length;

    int[] vis = new int[m];
    int[] ans = new int[m];
    int idx = 0;
    for (int i = 0; i < n; i++) {
      for (int j = 0; j < m; j++) {
        if (arr1[i] == arr2[j] && vis[j] == 0) {
          ans[idx] = arr1[i];
          vis[j] = 1;
          idx++;

        }
        if (arr2[j] > arr1[i]) {
          break;
        }
      }
    }

    for (int i = 0; i < idx; i++) {
      System.out.print(ans[i] + " ");
    }
  }

}
