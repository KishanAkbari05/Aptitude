
public class studentSeat {
   

        // public int maxStudents(char[][] seats) {
        //     int m = seats.length;
        //     int n = seats[0].length;
        //     int[] validMasks = new int[m];
    
        //     // Convert each row into a bitmask of valid seats
        //     for (int i = 0; i < m; i++) {
        //         int mask = 0;
        //         for (int j = 0; j < n; j++) {
        //             if (seats[i][j] == '.') {
        //                 mask |= (1 << j);
        //             }
        //         }
        //         validMasks[i] = mask;
        //     }
    
        //     Map<String, Integer> memo = new HashMap<>();
    
        //     return dfs(0, 0, validMasks, m, n, memo);
        // }
    
        // private int dfs(int row, int prevMask, int[] validMasks, int m, int n, Map<String, Integer> memo) {
        //     if (row == m) return 0;
    
        //     String key = row + "," + prevMask;
        //     if (memo.containsKey(key)) return memo.get(key);
    
        //     int max = 0;
    
        //     // Try all possible seatings for current row
        //     for (int currMask = 0; currMask < (1 << n); currMask++) {
        //         if ((currMask & validMasks[row]) == currMask && isValid(currMask, n) &&
        //             noCheating(currMask, prevMask)) {
        //             int count = Integer.bitCount(currMask);
        //             max = Math.max(max, count + dfs(row + 1, currMask, validMasks, m, n, memo));
        //         }
        //     }
    
        //     memo.put(key, max);
        //     return max;
        // }
    
        // private boolean isValid(int mask, int n) {
        //     // No adjacent students (left-right)
        //     return (mask & (mask >> 1)) == 0;
        // }
    
        // private boolean noCheating(int currMask, int prevMask) {
        //     // No upper-left or upper-right cheating
        //     return ((currMask << 1) & prevMask) == 0 && ((currMask >> 1) & prevMask) == 0;

        
        private int max = 0;

    public int maxStudents(char[][] seats) {
        backtrack(seats, 0, 0, 0);
        return max;
    }

    private void backtrack(char[][] seats, int row, int col, int count) {
        int m = seats.length, n = seats[0].length;

        if (col == n) {
            row++;
            col = 0;
        }

        if (row == m) {
            max = Math.max(max, count);
            return;
        }

        // Skip this seat
        backtrack(seats, row, col + 1, count);

        // Try to place student if seat is usable
        if (seats[row][col] == '.' && canSit(seats, row, col)) {
            seats[row][col] = 's'; // mark as student
            backtrack(seats, row, col + 1, count + 1);
            seats[row][col] = '.'; // backtrack
        }
    }

    private boolean canSit(char[][] seats, int i, int j) {
        // Check left
        if (j > 0 && seats[i][j - 1] == 's') return false;
        // Check right
        if (j < seats[0].length - 1 && seats[i][j + 1] == 's') return false;
        // Check upper-left
        if (i > 0 && j > 0 && seats[i - 1][j - 1] == 's') return false;
        // Check upper-right
        if (i > 0 && j < seats[0].length - 1 && seats[i - 1][j + 1] == 's') return false;

        return true;
    }
        
    
        // Testing the example input
        public static void main(String[] args) {
            studentSeat sol = new studentSeat();
    
            char[][] seats = {
                {'#', '.', '.', '.','#'},
                {'.', '#', '.', '#', '.'},
                {'.', '.','#', '.', '.'},
                {'.', '#', '.', '#', '.'},
                {'#', '.', '.', '.','#'}
            };
    
            System.out.println(sol.maxStudents(seats));  // Output: 10
        }
    
}
