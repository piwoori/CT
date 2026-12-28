package level2._118667;

import java.util.*;

public class PG118667 {
    public int solution(int[] queue1, int[] queue2){
        Queue<Integer> q1 = new LinkedList<>();
        Queue<Integer> q2 = new LinkedList<>();

        long sum1 = 0;
        long sum2 = 0;

        for(int num : queue1){
            q1.add(num);
            sum1 += num;
        }

        for(int num : queue2){
            q2.add(num);
            sum2 += num;
        }

        long total = sum1 + sum2;

        if(total % 2 != 0){
            return -1;
        }

        long target = total / 2;
        int count = 0;
        int limit = queue1.length * 3;

        while(count < limit){
            if(sum1 == target){
                return count;
            }

            if(sum1 > target){
                int num = q1.poll();
                q2.add(num);

                sum1 -= num;
                sum2 += num;
            }
            else{
                int num = q2.poll();
                q1.add(num);

                sum2 -= num;
                sum1 += num;
            }

            count++;
        }

        return sum1 == target ? count : -1;
    }
}