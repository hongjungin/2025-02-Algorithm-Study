import java.util.*;

class Solution {
    // 아래 -> 오른 -> 대각선 위
    static int[] dr = {1, 0, -1};
    static int[] dc = {0, 1, -1};
    public int[] solution(int n) {
        int[] answer = new int[n*(n+1)/2];
        
        int[][] board = new int[n][n];
        
        int num = 1;
        int row = -1;
        int col = 0;
        int dir = 0;
        
        for (int i = n; i > 0; i--) {
            int d = dir % 3;
        
            for (int j = 0; j < i; j++) {
                int nr = row + dr[d];
                int nc = col + dc[d];
                row = nr;
                col = nc;
                board[row][col] = num;
                num++;
            }
            dir++;
        }
        
        int count = 1;
        int idx = 0;
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < count; j++) {
                answer[idx] = board[i][j];
                idx++;
            }
            count++;
        }
        
        return answer;
    }
}