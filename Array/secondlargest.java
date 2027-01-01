package Array;

public class secondlargest {
  public static int secLargestElement(int[] arr) {
    int large = arr[0];
    int sLarge = arr[0];

    for (int i = 0; i < arr.length; i++) {
      large = Math.max(large, arr[i]);
    }

    for (int i = 0; i < arr.length; i++) {
      if (sLarge < arr[i] && arr[i] != large) {
        sLarge = arr[i];

      }
    }
    return sLarge;
  }

  public static void main(String[] args) {
    int[] arr = { 3, 9, 22, 34, 0 };
    int sLarge = secLargestElement(arr);
    System.out.println(sLarge);

  }
}
