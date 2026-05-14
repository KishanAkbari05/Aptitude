public class prog33 {
    public static void main(String[] args) {
        int arr[]={1, 2, 3, 4, 5, 6};
        int d = 2;

        rotateArray(arr, d);
    }


    public static void rotateArray(int[] arr, int d) { 
        int[] arrnew=new int[arr.length];
        int p=d;
        if(p>=arr.length){
            p=p-arr.length;}
        for (int i = 0; i <= arr.length - 1; i++) {
            
            if(p>=(arr.length )){
                p=0;
              }
            arrnew[i] = arr[p];
            p++;
            
        }
        System.out.println("Rotated Array:");
        for(int i=0;i<arrnew.length;i++){
            System.out.print(arrnew[i] + " ");
        }
        System.out.println();
    }
}
