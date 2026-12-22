package level1._92334;

import java.util.*;

public class PG92334 {
    public int[] solution(String[] id_list, String[] report, int k){
        int[] answer = new int[id_list.length];

        // 신고 당한 유저
        Map<String, Set<String>> reportMap = new HashMap<>();
        // 유저 이름
        Map<String, Integer> indexMap = new HashMap<>();

        for(int i = 0; i < id_list.length; i++){
            reportMap.put(id_list[i], new HashSet<>());
            indexMap.put(id_list[i], i);
        }

        for(String r : report){
            String[] split = r.split(" ");

            String from = split[0];
            String to = split[1];

            // 누가 신고를 당했는지가 기준
            reportMap.get(to).add(from);
        }

        for(String id : id_list){
            Set<String> reporters = reportMap.get(id);

            if(reporters.size() >= k){
                for(String reporter : reporters){
                    answer[indexMap.get(reporter)]++;
                }
            }
        }

        return answer;

    }
}