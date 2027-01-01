package Array;

public class rotateByK1 {
  public static void rotationByK(int arr[] , int n, int k){
    k=k%n;
    int[] temp=new int[k];

    for(int i=0; i<k;i++){
      temp[i]=arr[i];
    }

    for(int i=k; i<n;i++){
      arr[i-k]=arr[i];
    }
    for(int i=n-k;i<n;i++){
      arr[i]=temp[i-(n-k)];
    }

    for(int val: arr){
      System.out.print(val+" ");
    }
  }
  public static void main(String[] args) {
    int[] arr={1,2,3,4,5,6};
    int n=arr.length;
    int k=3;
    rotationByK(arr, n, k);
  }
}
