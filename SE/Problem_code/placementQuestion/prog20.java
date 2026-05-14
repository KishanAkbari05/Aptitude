public class prog20 {
   public static void main(String[] args) {
    
    int[][] matrix = {
        {1, 2, 3, 4},
        {4, 3, 2, 1},
        {7, 8, 9, 6},
        {6, 5, 4, 3}
    };

    findDiagonal(matrix);
   }

   public static void findDiagonal(int[][] matrix){
    int pd=0;
    int sd=0;

    for(int i=0;i<matrix.length;i++){
        for(int j=0;j<matrix.length;j++){
            if(i==j){
                pd=pd+matrix[i][j];
            }
        }
    }

    for(int i=0;i<matrix.length;i++){
        for(int j=matrix.length-1;j>=0;j--){
            if(i + j == matrix.length - 1){
                sd=sd+matrix[i][j];
            }
        }
    }

    System.out.println("Principal Diagonal : "+pd);
    System.out.println("Secoundary Diagonal: "+sd);
   }
    
}
