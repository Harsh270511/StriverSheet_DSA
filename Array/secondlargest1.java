package Array;

public class secondlargest1 {
  public static void main(String[] args) {
    int[] arr={1,2,4,7,7,5};
    int large=arr[0];
    int sLarge=arr[0];
    for(int i=0; i<arr.length;i++){
      if(arr[i] > large ){
        sLarge=large;
        large=arr[i];
      }
      else if(arr[i] <large && arr[i] >sLarge){
        sLarge=arr[i];
      }
    }
    System.out.println(sLarge);
  }
}
