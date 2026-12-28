package level2._42839;

import java.util.*;

public class PG42839 {
    Set<Integer> set = new HashSet<>();
    boolean[] visited;

    public int solution(String numbers) {
        visited = new boolean[numbers.length()];

        dfs(numbers, "");

        int answer= 0;

        for(int num : set){
            if(isPrime(num)){
                answer++;
            }
        }

        return answer;
    }

    private void dfs(String numbers, String current){}
}