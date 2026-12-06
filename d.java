import java.util.Scanner;
class d{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the amounts: ");
        int a1=sc.nextInt();
        int a2=sc.nextInt();
        int[] arr1=new int[a1];
        int[] arr2=new int[a2];
        System.out.println("enter the elements of the first array: ");
        for(int i=0; i<a1; i++){
            arr1[i]=sc.nextInt();
        }
        System.out.println("enter the elements of the second array: ");
        for(int j=0; j<a2; j++){
            arr2[j]=sc.nextInt();
        }
        System.out.println("merging...");
        int[] arr3=new int[a1+a2];
        for(int x=0; x<a1; x++){
            arr3[x]=arr1[x];
        }
        for(int y=arr1.length; y<(a1+a2); y++){
            arr3[y]=arr2[y-arr1.length];
        }
        System.out.println(arr3);
    }

 public static int[] bubble(int[] arr3, int amount){
        int temp;
        boolean swapped;
        for(int i=0; i<amount; i++){
            swapped = false;
            for(int j=0; j<amount-i-1; j++){
                if(arr3[j]>=arr3[j+1]){
                    temp=arr3[j];
                    arr3[j]=arr3[j+1];
                    arr3[j+1]=temp;
                    swapped=true;
                }
            }
            if (!swapped){
                break;
            }
        }
    }
}