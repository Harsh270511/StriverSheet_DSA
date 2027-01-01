//this is the merge sort code
package Sorting;

public class mergeSort {
  public static void merged(int[] arr, int low, int mid, int high) {
    int[] temp = new int[arr.length];
    int left = low;
    int right = mid + 1;
    int idx = 0;
    while (left <= mid && right <= high) {
      if (arr[left] <= arr[right]) {
        temp[idx++] = arr[left];
        left++;
      } else {
        temp[idx++] = arr[right];
        right++;
      }
    }

    while (left <= mid) {
      temp[idx++] = arr[left];
      left++;
    }
    while (right <= high) {
      temp[idx++] = arr[right];
      right++;
    }
    for(int i=low; i<=high; i++){
      arr[i]=temp[i-low];
    }

  }

  public static void merging(int[] arr, int low, int high) {
    if (low >= high) {
      return;
    }
    int mid = (low + high) / 2;
    merging(arr, low, mid);
    merging(arr, mid + 1, high);
    merged(arr, low, mid, high);
  }

  public static void main(String[] args) {
    int[] arr = { 3, 2, 4, 1, 3 };
    merging(arr, 0, arr.length - 1);
    for (int val : arr) {
      System.out.print(val + " ");
    }
  }
}
