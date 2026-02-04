import java.util.Scanner;

class prifix {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

   
        int[] prefix = new int[n];
        prefix[0] = arr[0];
        System.out.println("Prefix Sum Array: " + prefix[0]);
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
            System.out.println("Prefix Sum Array: " + prefix[i]);
        }