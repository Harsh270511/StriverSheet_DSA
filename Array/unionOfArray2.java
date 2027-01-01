package Array;

import java.util.*;

public class unionOfArray2 {
  public static List<Integer> union1(int[] arr1, int[] arr2){
    int n=arr1.length;
    int m=arr2.length;

    int i=0;
    int j=0;

    List<Integer> union= new ArrayList<>();
    while(i <n && j <m){
      int currentval;
      if(arr1[i] <arr2[j]){
        currentval=arr1[i];
        i++;
      }
      else if(arr1[i] > arr2[j]){
        currentval=arr2[j];
        j++;
      }
      else{
        currentval=arr1[i];
        i++;
        j++;
      }
      if(union.isEmpty() || union.get(union.size()-1) !=currentval){
        union.add(currentval);
      }
    }

    while(i <n){
      if(union.isEmpty() || union.get(union.size()-1) != arr1[i]){
        union.add(arr1[i]);
      }
      i++;
    }
    while(j <m){
      if(union.isEmpty() || union.get(union.size()-1) !=arr2[j]){
        union.add(arr2[j]);
      }
      j++;
    }
    return union;
  }
 public static void main(String[] args) {
  int[] arr1={1,1,2,3,4,5};
  int[] arr2={2,3,4,4,5,6};

  System.out.print(union1(arr1, arr2));

 } 
}
