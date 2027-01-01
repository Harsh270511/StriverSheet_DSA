package Array;

public class CheckSortArr {
  public static boolean checkSortedArray(int[] arr, int n){
    for(int i=0;i<arr.length-1;i++){
      if(arr[i] >arr[i+1]){
        return false;
      }
    }
    return true;
  }
  public static void main(String[] args) {
    int[] arr={1,2,3,4,5,6};
    int n=arr.length;

    System.out.println(checkSortedArray(arr, n));
  }
}
