package Array;

public class rotateByOne {
  public static void rotationByOne(int[] arr, int n){
    int temp=arr[0];
    for(int i=0;i<n-1;i++){
      arr[i]=arr[i+1];
    }
    arr[n-1]=temp;

    for(int val: arr){
      System.out.print(val+" ");
    }
  }
  public static void main(String[] args) {
    int[] arr={1,2,3,4,5};
    int n=arr.length;
    rotationByOne(arr, n);
  }
}
