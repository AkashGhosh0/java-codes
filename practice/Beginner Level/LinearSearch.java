/*Linear Search
Search for a given element in an array and return its index. If not found, return -1. */

public class LinearSearch {

    public int linearSearch(int arr[], int tergat){

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == tergat){
                return i;
            }
            else{
                continue;
            }
        }
        return -1;
    }

    public static void main(String[] a)
    {
        LinearSearch obj = new LinearSearch();
        int array[] = {2, 4, 6, 7, 8, 1, 3 , 5};
        int target = 6;

        int result = obj.linearSearch(array, target);
        System.out.println("the element position is :- " + (result + 1));
    }
}