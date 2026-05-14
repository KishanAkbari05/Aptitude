public class prog15 {
    public static void main (String [] args ){
        int arr[]={1, 94, 93, 1000, 5, 92, 78};
        macConsecutive(arr);
    }

    public static void macConsecutive(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        int count = 0;
        int maxCount = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] + 1 == arr[i + 1]) {
                count++;
            } else {
                maxCount = Math.max(maxCount, count);
                count = 0;
            }
        }
        maxCount = Math.max(maxCount, count);
        System.out.println("Maximum consecutive elements: " + (maxCount + 1));
    }
}
