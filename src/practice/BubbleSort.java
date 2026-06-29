package practice;

import java.util.Scanner;

public class BubbleSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số lượng phần tử của mảng: ");
        if (!sc.hasNextInt()) {
            System.err.println("Sai định dạng! Kích thước mảng phải là một số nguyên.");
            sc.close();
        }
        int size = Integer.parseInt(sc.nextLine());
        int[] arr = new int[size];
        System.out.println("Nhập các phần tử của mảng:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print("Phần tử thứ " + (i + 1) + ": ");
            if (!sc.hasNextInt()) {
                System.err.println("Giá trị nhập vào không phải là số nguyên hợp lệ!");
                sc.close();
            }
            arr[i] = Integer.parseInt(sc.nextLine());
        }

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        System.out.println("Mảng sau khi sắp xếp giảm dần: ");
        for (int value: arr) {
            System.out.print(value + " ");
        }
        System.out.println();
        sc.close();
    }
}
