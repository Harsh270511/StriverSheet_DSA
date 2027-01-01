package Array;

import java.util.Arrays;

public class rotateByK {

  public static void reverseArr(int[] nums, int low, int high){
    while(low <high){
      int temp=nums[low];
      nums[low]=nums[high];
      nums[high]=temp;
      low++;
      high--;
    }
  }
  public static void Leftrotate(int[] nums, int k){
    if(nums.length <=1){
      return;
    }
    int n=nums.length;
    k=k%n;
    if(k==0){
      return ;
    }

    reverseArr(nums, 0, k-1);
    reverseArr(nums, k, n-1);

    reverseArr(nums, 0, n-1);
  }
    public static void main(String[] args) {
   int[] nums={1,2,3,4,5,6,7} ;
   int k=3;
   Leftrotate(nums, k);
   System.out.println(Arrays.toString(nums));
   
  }
}
