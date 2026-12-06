import java.util.Scanner;
class sort{
    public static int[] bubble(int[] arr, int amount) {
        int temp;
        boolean swapped;
        for (int i = 0; i < amount; i++) {
            swapped = false;
            for (int j = 0; j < amount - i - 1; j++) {
                if (arr[j] >= arr[j + 1]) {
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    static void printarr(int[] arr, int amount){
        for(int i=0; i<amount; i++){
            System.out.print(arr[i]+" ");
        }
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("enter the number of elements you would like: ");
    int amount = sc.nextInt();
    int[] arr = new int[amount];
    System.out.println("enter the elements: ");
    for (int i = 0; i < amount; i++) {
        arr[i] = sc.nextInt();
    }
    bubble(arr, amount);
}
    }
}
}