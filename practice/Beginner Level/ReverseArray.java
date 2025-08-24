/*Reverse an Array
Given an array of integers, reverse it without using another array. */

public class ReverseArray {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5 };

        int n = arr.length - 1;
        int temp = 0;

        for (int i = 0; i <= n / 2; i++) {
            temp = arr[i];
            arr[i] = arr[n - i];
            arr[n - i] = temp;
        }

        System.out.println("the answer of the reverse number:- ");
        for (var j : arr) {
            System.err.println(j);
        }
    }
}