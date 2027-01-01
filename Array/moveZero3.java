package Array;

public class moveZero3 {
  public static int[] movingZeroes(int[] arr, int n) {
    int j = -1;
    for (int i = 0; i < n; i++) {
      if (arr[i] == 0) {
        j = i;
        break;
      }
    }
    if(j==-1){
      return arr;
    }
    for (int i = j + 1; i < n; i++) {
      if (arr[i] != 0) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        j++;
      }
    }
    return arr;
  }

  public static void main(String[] args) {
    int[] arr={1,0,2,0,3,4,0,0};
    int n=arr.length;
    movingZeroes(arr, n);
    for(int val: arr){
      System.out.print(val+" ");
    }
  }
}
