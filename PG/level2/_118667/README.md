# [level2] 두 큐 합 같게 만들기 - 118667

[문제 링크](https://school.programmers.co.kr/learn/courses/30/lessons/118667)

### 분류
- Queue

### 문제 요약
- 길이가 같은 두 개의 큐를 나타내는 정수 배열 queue1, queue2 매개변수
  - 1 ≤ queue1의 길이 = queue2의 길이 ≤ 300,000
  - 1 ≤ queue1의 원소, queue2의 원소 ≤ 10^9
  - 언어에 따라 합 계산 과정 중 산술 오버플로우 발생 가능성이 있으므로 long type 고려가 필요
- 길이가 같은 두 개의 큐가 주어짐
- 나의 큐를 골라 원소를 추출(pop)하고, 추출된 원소를 다른 큐에 집어넣는(insert) 작업을 통해 각 큐의 원소 합이 같게 할 때의 필요한 작업의 최소 횟수를 구하고자
- 한 번의 pop과 한 번의 insert를 합쳐서 작업을 1회 수행한 것으로 간주
- 큐는 먼저 집어넣은 원소가 먼저 나오는 구조
  - 문제에서는 큐를 배열로 표현
  - 원소가 배열 앞쪽에 있을수록 먼저 집어넣은 원소임을 의미
  - 즉, pop을 하면 배열의 첫 번째 원소가 추출되며, insert를 하면 배열의 끝에 원소가 추가
- 각 큐의 원소 합을 같게 만들기 위해 필요한 작업의 최소 횟수 리턴
  - 단, 어떤 방법으로도 각 큐의 원소 합을 같게 만들 수 없는 경우, -1 리턴

### 풀이 아이디어
- queue1 배열을 큐로 나타내는 Queue<Integer> q1을 LinkedList 구현체로 초기화
- queue2 배열을 큐로 나타내는 Queue<Integer> q2를 LinkedList 구현체로 초기화
- queue1 원소의 합을 나타내고 정수 변수를 long 타입인 sum1을 0으로 초기화
- queue2 원소의 합을 나타내고 정수 변수를 long 타입인 sum2를 0으로 초기화
- 정수 변수 num이 queue1을 도는 for문 실행
  - q1.add(num) 실행해 큐에 추가
  - sum1 += num 실행해 합 구하기
- 정수 변수 num이 queue2를 도는 for문 실행
  - q2.add(num) 실행해 큐에 추가
  - sum2 += num 실행해 합 구하기
- long 타입의 정수 변수 total을 sum1 + sum2로 초기화
- 합이 홀수 일 때는 불가능하므로 total % 2 != 0 조건식 만족 시
  - -1 리턴
- long 타입의 정수 변수 target을 total / 2로 초기화
- 작업 횟수를 나타내는 정수 변수 count를 0으로 초기화
- 작업 횟수에 제한을 두는 정수 변수 limit을 queue1.length * 3으로 초기화
  - 두 큐의 전체 원소 개수는 2N
  - 합이 같은 연속 구간이 존재할 경우 그 구간이나 나머지 절반 구간을 이용
  - 한쪽은 0부터 2N, 다른쪽은 N부터 2N까지 탐색
  - 총 3N
- count < limit 조건식을 만족하는 while문 실행
  - sum1 == target 조건식 만족 시
    - count 리턴
  - sum1 > target 조건식 만족 시
    - 정수 변수 num을 q1.poll()로 초기화
    - q2.add(num) 살향
    - sum1 -= num, sum2 += num 실행
  - 그 외일 때
    - 정수 변수 num을 q2.poll()로 초기화
    - q1.add(num) 실행
    - sum2 -= num, sum1 += num 실행
  - count++ 실행
- sum1 == target ? count : -1 리턴