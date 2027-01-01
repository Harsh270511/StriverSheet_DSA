package Array;

public class largestElement {
  public static int maxElement(int[] arr) {
    int max = arr[0];
    int idx = 0;

    for (int i = 0; i < arr.length; i++) {
      if (arr[i] > max) {
        max = arr[i];
        idx = i;
      }

    }
    System.out.println(idx);  
    return max;
  }

  public static void main(String[] args) {
    int[] arr = { 3, 3, 0, 99, -40 };
    int res = maxElement(arr);
    System.out.println(res);

  }
}
