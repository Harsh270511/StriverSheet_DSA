//Descending order selection sort
package Sorting;

public class selectSort2 {
  public static void main(String[] args) {
    int[] arr = { 13, 46, 24, 52, 20, 9 };
    int n = arr.length;

    for (int i = 0; i <= n - 2; i++) {
      int max = i;

      for (int j = i+1; j <= n - 1; j++) {
        if (arr[j] > arr[max]) {
          max = j;
        }
      }
      int temp = arr[i];
      arr[i] = arr[max];
      arr[max] = temp;
    }

    for (int val : arr) {
      System.out.print(val + " ");
    }
  }
}
