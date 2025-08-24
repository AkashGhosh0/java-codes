/*Count Occurrences
Count how many times a given number appears in an array. */
import java.util.Scanner;
public class CountOccurrences {

    public int countOccurrences(int arr[], int tergat) {

        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == tergat) {
                count += 1;
            } else {
                continue;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        CountOccurrences obj = new CountOccurrences();
        Scanner user_input = new Scanner(System.in);

        int arr[] = { 1, 2, 3, 4, 5, 2, 2, 2, 5, 4, 7, 8 };
        System.out.print("give me the tergat number :- ");
        int tergat = user_input.nextInt();

        int result = obj.countOccurrences(arr, tergat);
        System.out.println("The number " + tergat + " appears " + result);
    }
}