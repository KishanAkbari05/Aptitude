//print the swastik pattern having row=7 and coloumn=7

public class prog3 {
    public static void main(String[] args) {
        int row = 7, col = 7;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if((j==3&&i>=0) || (i==3&&j>=0) || (j==0&&i<=2) || (i==0&&j>=4) || (i==6&&j<=2) || (j==6&&i>=4) || (i==0&&j>=4)) {
                    System.out.print("* ");
                } 
                else {
                    System.out.print("  ");
                }
            }
            System.out.println(" ");
        }
    }
    
}
