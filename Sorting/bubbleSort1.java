//Bubble sort in ascending order
package Sorting;

public class bubbleSort1 {
  public static void main(String[] args) {
    int[] arr = { 5, 4, 1, 3, 2 };

    int n = arr.length;

    for (int i = n - 1; i >= 1; i--) {
      for (int j = 0; j < i ; j++) {
        if (arr[j] > arr[j + 1]) {
          int temp = arr[j];
          arr[j] = arr[j + 1];
          arr[j + 1] = temp;
        }
      }
    }
    for (int val : arr) {
      System.out.print(val + " ");
    }
  }
}
