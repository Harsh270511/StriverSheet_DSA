package Array;

public class LongestSubarray1 {
  public static void main(String[] args) {
    int[] arr={1,2,3,1,1,1,1,4,2,3};
    int d=3;
    int n=arr.length;

    int len=0;
    for(int i=0; i<n; i++){
      for(int j=i; j<n;j++){
        int sum=0;
        for(int k=i; k<=j;k++){
          sum +=arr[k];
        }
          if(sum==d){
            len=Math.max(len, j-i+1);
          
        }
      }
    }
    System.out.println(len);
  }
}
