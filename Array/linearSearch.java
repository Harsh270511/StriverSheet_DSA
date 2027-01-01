package Array;

public class linearSearch {
  public static int search(int[] arr, int target) {
    int n = arr.length;

    for (int i = 0; i < n; i++) {
      if (arr[i] == target) {
        return i;
      }
    }
    return -1;
  }

  public static void main(String[] args) {
    int[] arr = { 2, 3, 4, 5, 3 };
    int target = 3;
    int ans = search(arr, target);
    System.out.println(ans);
  }
}
