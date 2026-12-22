# [level1] 신고 결과 받기 - 92334

[문제 링크](https://school.programmers.co.kr/learn/courses/30/lessons/92334)

### 분류
- HashMap
- HashSet

### 문제 요약
- 자연용자의 ID가 담긴 문자열 배열 id_list, 각 이용자가 신고한 이용자의 ID 정보가 담긴 문자열 배열 report, 정지 기준이 되는 신고 횟수 k 매개변수
  - 2 ≤ id_list의 길이 ≤ 1,000
    - 1 ≤ id_list의 원소 길이 ≤ 10
    - id_list의 원소는 이용자의 id를 나타내는 문자열이며 알파벳 소문자로만 이루어져 있음
    - id_list에는 같은 아이디가 중복해서 들어있지 않음
  - 1 ≤ report의 길이 ≤ 200,000
    - 3 ≤ report의 원소 길이 ≤ 21
    - report의 원소는 "이용자id 신고한id"형태의 문자열
    - 예를 들어 "muzi frodo"의 경우 "muzi"가 "frodo"를 신고했다는 의미
    - id는 알파벳 소문자로만 이루어져 있음
    - 이용자id와 신고한id는 공백(스페이스)하나로 구분되어 있음
    - 자기 자신을 신고하는 경우는 없음
  - 1 ≤ k ≤ 200, k는 자연수
- 신입사원 무지는 게시판 불량 이용자를 신고하고 처리 결과를 메일로 발송하는 시스템을 개발
- 무지가 개발하려는 시스템은 다음과 같음
  - 각 유저는 한 번에 한 명의 유저를 신고할 수 있음
    - 신고 횟수에 제한은 없고 서로 다른 유저를 계속해서 신고할 수 있음
    - 한 유저를 여러 번 신고할 수도 있지만, 동일한 유저에 대한 신고 횟수는 1회로 처리
  - k번 이상 신고된 유저는 게시판 이용이 정지되며, 해당 유저를 신고한 모든 유저에게 정지 사실을 메일로 발송합
    - 유저가 신고한 모든 내용을 취합하여 마지막에 한꺼번에 게시판 이용 정지를 시키면서 정지 메일을 발송
- 각 유저별로 처리 결과 메일을 받은 횟수를 담은 배열 리턴
  - 배열은 id_list에 담긴 id 순서대로 각 유저가 받은 결과 메일 수를 담음

### 풀이 아이디어
- 각 유저별로 처리 결과 메일을 받은 횟수를 나타내는 정수 배열 answer을 id_list.length 크기로 초기화
- 각 유저별로 신고 당한 유저를 나타내는 Map<String, Set<String>> reportMap을 HashMap으로 초기화
- 각 유저 이름과 순번을 나타내는 Map<String, Integer> indexMap을 HashMap으로 초기화
- 정수 변수 i가 0부터 id_list.length 전까지 도는 for문 실행
  - reportMap.put(id_list[i], new HashSet<>()) 실행해 각 유저별로 HashSet 부여
  - indexMap.put(id_list[i], i) 실행해 유저별 순번 저장
- 문자열 r 변수가 report 배열을 도는 for문 실행
  - 문자열 배열 split을 r.split(" ")으로 초기화
  - 문자열 from을 split[0]으로 문자열 to를 split[1]으로 초기화
  - reportMap.get(to).add(from) 실행해 신고를 당한 사람을 기준으로 정리
- 문자열 변수 id가 id_list 배열을 도는 for문 실행
  - Set<String> reporters을 reportMap.get(id)로 초기화
  - reporters.size() >= k 조건식 만족 시
    - 문자열 report가 reporters를 도는 for문 실행
      - answer[indexMap.get(reporter)]++ 실행해 횟수 증가
- answer 리턴