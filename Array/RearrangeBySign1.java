package Array;

public class RearrangeBySign1 {
  public static void rearrange(int[] arr, int n){
    int[] pos=new int[n/2];
    int []neg= new int[n/2];
    int idx1=0;
    int idx2=0;

    for(int i=0; i<n;i++){
      if(arr[i]>=0){
        pos[idx1++]=arr[i];
      }
      if(arr[i] <0){
        neg[idx2++]=arr[i];
      }
    }

    for(int i=0; i<n/2;i++){
      arr[i*2]=pos[i];
      arr[i*2+1]=neg[i];
    }
  }
  public static void main(String[] args) {
    int[] arr={3,1,-2,-5,2,-4};
    int n=arr.length;

    rearrange(arr, n);
    for(int val: arr){
      System.out.print(val+" ");
    }
  }

}
