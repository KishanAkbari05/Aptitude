public class prog40 {
    public static void main(String[] args) {
        int[] arr={4,2,6};

        nonDecreasing(arr);
    }

    public static void nonDecreasing(int[] arr) {
       int count=0;

        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                count++;
            }
        }

        if (count == 1) {
            System.out.println("True");
        } else {
            System.out.println("False");
        }
    }
}
