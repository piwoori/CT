package level2._42839;

import java.util.*;

public class PG42839 {
    // 만들어진 숫자를 중복 없이 저장
    Set<Integer> set = new HashSet<>();
    // 각 자리의 숫자를 사용했는지 확인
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

    private void dfs(String numbers, String current){
        if(!current.isEmpty()){
            set.add(Integer.parseInt(current));
        }

        for(int i = 0; i < numbers.length(); i++){
            if(!visited[i]){
                visited[i] = true;

                dfs(numbers, current + numbers.charAt(i));

                visited[i] = false;
            }
        }
    }

    private boolean isPrime(int num){
        if(num < 2){
            return false;
        }

        for(int i = 2; i * i <= num; i++){
            if(num % i == 0){
                return false;
            }
        }

        return true;
    }
}