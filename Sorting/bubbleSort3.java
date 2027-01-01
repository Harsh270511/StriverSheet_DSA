//optimizing when array is already sorted and also i mention how many time this (System.out.println("run");) will print in case of sorted array will not print any time but if the array is not sorted then it will print sometimes

package Sorting;

public class bubbleSort3 {
  public static void main(String[] args) {
    int[] arr = { 1,2,3,4,5};
    int n = arr.length;
    for (int i = n - 1; i >= 1; i--) {
      int isSwap = 0;
      for (int j = 0; j < i; j++) {
        if (arr[j] > arr[j + 1]) {
          int temp = arr[j];
          arr[j] = arr[j + 1];
          arr[j + 1] = temp;
          isSwap = 1;
        }
      }
      if (isSwap == 0) {
        break;
      }
      System.out.println("run");
    }
    for (int val : arr) {
      System.out.print(val + " ");
    }
  }
}
