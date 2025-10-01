import java.util.Scanner;
import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Nhập kích thước mảng 1");
        int n1 = input.nextInt();
        System.out.println("Nhập các phần tử mảng 1");
        int[] arr1 = new int[n1];
        for (int i = 0; i < n1; i++) {
            arr1[i] = input.nextInt();
        }

        System.out.println("Nhập kích thước mảng 2");
        int n2 = input.nextInt();
        System.out.println("Nhập các phần tử mảng 2");
        int[] arr2 = new int[n2];
        for (int i = 0; i < n2; i++) {
            arr2[i] = input.nextInt();
        }

        int n3 = n1 + n2;
        int[] arr3 = new int[n3];

        for (int i = 0; i < n1; i++) {
            arr3[i] = arr1[i];
        }
        for (int i = 0; i < n2; i++) {
            arr3[n1 + i] = arr2[i];
        }

        System.out.println("Mảng thứ 3 là: " + Arrays.toString(arr3));
    }
}
