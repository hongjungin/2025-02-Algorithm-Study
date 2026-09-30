import java.util.*;

// 안입는 거 포함 경우의 수 - 1
// 의상 종류로 묶는 자료 구조 필요
// 한 종류 당 최대 1개 선택 가능.

class Solution {
    public int solution(String[][] clothes) {
        
        Map<String, Integer> map = new HashMap<>();
        
        for (int i = 0; i < clothes.length; i++) {
            map.put(clothes[i][1], map.getOrDefault(clothes[i][1],0) + 1);
        }
        
        int answer = 1;
        
        for (int count : map.values()) {
            answer *= count + 1;
        }
        return answer - 1;
    }
}