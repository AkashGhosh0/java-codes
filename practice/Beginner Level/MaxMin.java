/*Find Minimum and Maximum
Given an array of integers, find the smallest and largest element. */

public class MaxMin {

    public static void maxNumber(int array[]){
        int temp = 0;

        for(int i = 0; i <= array.length-1; i++){
            if (array[i] >  temp) {
                temp = array[i];
            } else {
                continue;
            }
        }
        System.out.println("max number is :- " + temp);
    }

    public void minNumber(int array[]){
        int temp = 1;

        for(int i = 0; i <= array.length-1; i++){
            if (array[i] <  temp) {
                temp = array[i];
            } else {
                continue;
            }
        }
        System.out.println("min number is :- " + temp);
    }

    public static void main(String[] args){

        MaxMin obj = new MaxMin();

        int array[] = {1, 2, 3, 4, 5, 6};
        maxNumber(array);
        obj.minNumber(array);
    }
}