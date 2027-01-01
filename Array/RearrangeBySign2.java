//when positive not equals to negative 
package Array;

import java.util.ArrayList;

public class RearrangeBySign2 {
  public static  void arrangeBySignWhenPosNNeg(int[] arr,int n){
    ArrayList<Integer> pos = new ArrayList<>();
    ArrayList<Integer> neg= new ArrayList<>();

    for(int i=0; i<n; i++){
      if(arr[i] >0){
        pos.add(arr[i]);
      }
      else{
        neg.add(arr[i]);
      }
    }
    
    if(pos.size() > neg.size()){
      for(int i=0; i<neg.size();i++){
        arr[i*2]=pos.get(i);
        arr[i*2+1]=neg.get(i);
      }
      int idx=neg.size()*2;
      for(int i=neg.size();i<pos.size();i++){
        arr[idx]=pos.get(i);
        idx++;
      }
    }
    else{
      for(int i=0; i<pos.size();i++){
        arr[i*2]=pos.get(i);
        arr[i*2+1]=neg.get(i);
      }

      int idx1=pos.size()*2;

      for(int i=pos.size();i<neg.size();i++){
        arr[idx1]=neg.get(i);
        idx1++;
      }
    }

  }
  public static void main(String[] args) {
    int[] arr = {3, 1, -2, -5, 2, -4,-8,-5 };
        int n = arr.length;

        arrangeBySignWhenPosNNeg(arr, n);

        for (int val : arr) {
            System.out.print(val + " ");
        }
  }
}
