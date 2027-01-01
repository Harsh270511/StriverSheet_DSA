package Sorting;

public class quickSort {

  public static int pivotFxn(int[] arr, int low, int high) {
    int pivot = arr[low];
    int i = low;
    int j = high;

    while (i < j) {
      while (arr[i] <= pivot && i <= high - 1) {
        i++;
      }
      while (arr[j] > pivot && j >= low + 1) {
        j--;
      }

      if (i < j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
      }
    }
    int temp = arr[low];
    arr[low] = arr[j];
    arr[j] = temp;

    return j;
  }

  public static void qs(int[] arr, int low, int high) {
    if (low < high) {
      int pIdx = pivotFxn(arr, low, high);
      qs(arr, low, pIdx - 1);
      qs(arr, pIdx + 1, high);
    }
  }

  public static void main(String[] args) {
    int[] arr = { 5,2,3,1};
    qs(arr, 0, arr.length - 1);

    for (int val : arr) {
      System.out.print(val + " ");
    }
  }
}
