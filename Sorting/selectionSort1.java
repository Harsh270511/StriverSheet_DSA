//Ascending order selection sort
package Sorting;

public class selectionSort1 {
  public static void main(String[] args) {
    int[] arr= {13,46,24,52,20,9};

    int n=arr.length;

    for(int i=0; i<=n-2; i++){
      int mini=i;

      for(int j=i+1; j<=n-1; j++){
        if(arr[j] <arr[mini]){
          mini=j;
          
        }
      }
      //swapping
      int temp=arr[i];
      arr[i]=arr[mini];
      arr[mini]=temp;
    }

    for(int i: arr){
      System.out.print(i+" ");
    }
  }
}
