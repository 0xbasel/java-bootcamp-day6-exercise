import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // 1. Write a Java program to test if the first and last element of an array of integers are same. The length of the array must be greater than or equal to 2.
        System.out.print("Enter the size of the array: ");
        int size = in.nextInt();

        if (size < 2) {
            System.out.println("The size should be greater than or equal 2");
        } else {
            int[] arr = new int[size];

            for (int i = 0; i < size; i++) {
                System.out.print("Enter number #" + (i + 1) + " in the array: ");
                int number = in.nextInt();
                arr[i] = number;
            }

            boolean isFirstNumEqualToLast = arr[0] == arr[arr.length - 1];
            System.out.println("Is first number equal to the last number? " + isFirstNumEqualToLast);
        }

        // 2. Write a Java program to find the numbers greater than the average of the numbers of a given array.
        int[] numbers = {1, 4, 17, 7, 25, 3, 100};
        int sum = 0;
        for (int n : numbers) {
            sum += n;
        }

        double avg = (double) sum / numbers.length;
        System.out.println("The average of said array is: " + avg);

        ArrayList<Integer> numbersGreaterThanAvg = new ArrayList<>();
        for (int n : numbers) {
            if (n > avg) {
                numbersGreaterThanAvg.add(n);
            }
        }

        System.out.println("The numbers in the said array that are greater than the average are: " + numbersGreaterThanAvg);

        // 3. Write a Java program to get the larger value between first and last element of an array of integers.
        int[] arr2 = {20, 30, 40};

        int largerValue;
        int firstElement = arr2[0];
        int lastElement = arr2[arr2.length - 1];
        if (firstElement > lastElement) {
            largerValue = firstElement;
        } else {
            largerValue = lastElement;
        }

        System.out.println("Larger value between first and last element: " + largerValue);

        // 4. Write a Java program to swap the first and last elements of an array and create a new array.
        int[] arr3 = {20, 30, 40};
        int[] newArr = new int[arr3.length];

        for (int i = 0; i < arr3.length; i++) {
            if (i == 0) {
                newArr[i] = arr3[arr3.length - 1];
            } else if (i == arr3.length - 1) {
                newArr[i] = arr3[0];
            } else {
                newArr[i] = arr3[i];
            }
        }

        System.out.println("New array after swapping the first and last elements: " + Arrays.toString(newArr));

        // 5. Write a program that places the odd elements of an array before the even elements.
        int[] arr4 = {2, 3, 40, 1, 5, 9, 4, 10, 7};

        ArrayList<Integer> evens = new ArrayList<>();
        ArrayList<Integer> odds = new ArrayList<>();

        for (int num : arr4) {
            if (num % 2 == 0) {
                evens.add(num);
            } else {
                odds.add(num);
            }
        }

        ArrayList<Integer> newList = new ArrayList<>(odds);
        newList.addAll(evens);

        System.out.println(newList);

        // 6. Write a program that test the equality of two arrays.
        int[] firstArr = {2, 3, 6, 6, 4};
        int[] secondArr = {2, 3, 6 , 6, 4};

        boolean equal = true;
        if (firstArr.length != secondArr.length) {
            equal = false;
        } else {
            for (int i = 0; i < firstArr.length; i++) {
                if (firstArr[i] != secondArr[i]) {
                    equal = false;
                    break;
                }
            }
        }

        System.out.println(equal);
    }
}
