// Given an array of positive integers arr[] of size n, the task is to find the second largest distinct element in the array. Note: If the second largest element does not exist, return -1. Input: arr[] = [12, 35, 1, 10, 34, 1] Output: 34 Explanation: The largest element of the array is 35 and the second largest element is 34. Input: arr[] = [10, 10, 10] Output: -1 Explanation: The largest element of the array is 10 there is no second largest element.
public class prog35 {
    public static void main(String[] args) {
        int arr[] = {10,10,10};
        System.out.println(secondLargest(arr));
    }

    public static int secondLargest(int arr[]) {
        if (arr.length < 2) {
            return -1; 
        
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        int largest = arr[arr.length - 1];
        int secondLargest = -1;

        for (int i = arr.length - 2; i >= 0; i--) {
            if (arr[i] < largest) {
                secondLargest = arr[i];
                break;
            }
        }

        return secondLargest;
    }
}