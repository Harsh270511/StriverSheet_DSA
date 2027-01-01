package Array;

public class sSmallest {
  public static int secondSmall(int[] arr, int n){
    int smallest=arr[0];
    int Ssmall=Integer.MAX_VALUE;

    for(int i=0; i<n;i++){
      if(arr[i] <smallest){
        Ssmall=smallest;
        smallest=arr[i];
      }
      else if(arr[i] !=smallest && Ssmall > arr[i]){
        Ssmall=arr[i];
      }
    }
    return Ssmall;
  }
  public static void main(String[] args) {
    int[] arr={1,2,7,7,5,4};
    int n= arr.length;
    int secSmallest=secondSmall(arr, n);
    System.out.println(secSmallest);
  }
}
