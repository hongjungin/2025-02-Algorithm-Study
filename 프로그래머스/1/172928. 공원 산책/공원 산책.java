import java.util.*;
// 지나다니는 길 O 장애물 X
// 명령을 수행하기 전 2가지 확인
// 1. 이동할 때 공원을 벗어나는지 
// 2. 이동 중 장애물을 만나는지
// -> 하나라도 해당되면 다음 명령
// S : 시작지점
class Solution {
    public int[] solution(String[] park, String[] routes) {
        int[] answer = new int[2];
        int n = park.length;
        int m = park[0].length();
        int row = 0;
        int col = 0;
        
        // System.out.println(n + " " + m);
        char[][] p = new char[n][m];
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                p[i][j] = park[i].charAt(j);
                if (park[i].charAt(j) == 'S'){
                    row = i;
                    col = j;
                }
            }
        }
        // 상하좌우
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        int d = 0;
        
        for (int i = 0; i < routes.length; i++) {
            char dir = routes[i].charAt(0);
            int count = routes[i].charAt(2) - '0';
            
            if (dir == 'N') {
                d = 0;
            } else if (dir == 'S') {
                d = 1;
            } else if (dir == 'W') {
                d = 2;
            } else {
                d = 3;
            }
            
            int nr = row;
            int nc = col;
            boolean canMove = true;
            
            for (int j = 0; j < count; j++) {
                
                if (nr + dr[d] < n && nr + dr[d] >= 0 && nc + dc[d] < m && nc + dc[d] >= 0) {
                    nr += dr[d];
                    nc += dc[d];
                    if (p[nr][nc] == 'X') {
                        canMove = false;
                        break;
                    }
                } else {
                    canMove = false;
                }
            }
            if (canMove) {
                row = nr;
                col = nc;
            }
            
        }
        
        answer[0] = row;
        answer[1] = col;
        
        return answer;
    }
}
