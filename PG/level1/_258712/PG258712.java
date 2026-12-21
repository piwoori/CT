package  PG.level1._258712;

import java.util.*;

public class PG258712{
    public int solution(String[] friends, String[] gifts{
        int n = friends.length;
        int answer = 0;

        Map<String, Integer> map = new HashMap<>();

        for(int i = 0; i < n; i++){
            map.put(friends[i], i);
        }

        int[][] arr = new int[n][n];
        int[] score = new int[n];

        for(String gift : gifts){
            String[] split = gift.split(" ");

            int from = map.get(split[0]);
            int to = map.get(split[1]);

            arr[from][to]++;
            score[from]++;
            score[to]--;
        }

        for(int i = 0; i < n; i++){
            int count = 0;

            for(int j = 0; j < n; j++){
                if(i == j){
                    continue;
                }

                if(arr[i][j] > arr[j][i]){
                    count++;
                }
                else if(arr[i][j] == arr[j][i] && score[i] > score[j]){
                    count++;
                }
            }

            answer = Math.max(answer, count);
        }

        return answer;
    }
}
