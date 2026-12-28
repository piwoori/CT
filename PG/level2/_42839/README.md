# [level2] 소수 찾기 - 42839

[문제 링크](https://school.programmers.co.kr/learn/courses/30/lessons/42839)

### 분류
- HashSet
- DFS

### 문제 요약
- 각 종이 조각에 적힌 숫자가 적힌 문자열 numbers 매개변수
  - numbers는 길이 1 이상 7 이하인 문자열
  - numbers는 0~9까지 숫자만으로 이루어져 있음
  - "013"은 0, 1, 3 숫자가 적힌 종이 조각이 흩어져있다는 의미
- 흩어진 종이 조각을 붙여 소수를 몇 개 만들 수 있는지 알아내려 함
- 종이 조각으로 만들 수 있는 소수의 개수 리턴

### 풀이 아이디어
- 만들어진 숫자를 중복 없이 저장하는 Set<Integer> set을 HashSet 구현체로 초기화
- 각 자리의 숫자를 사용했는지 확인하기 위한 boolean[] visited 선언
- 문자열 numbers를 매개변수로 하고 정수를 반환하는 solution 메소드 정의
  - visited를 new boolean[numbers.length()]로 초기화
  - dfs(numbers, "") 실행
  - 소수의 개수를 나타내는 정수 변수 answer를 0으로 초기화
  - 정수 변수 num이 set을 도는 for문 실행
  - isPrime(num) 조건식 만족 시
    - answer++ 실행
  - answer 리턴
- 문자열 변수 numbers와 문자열 변수 current를 매개변수로 하는 dfs 매소드 정의
  - !current.isEmpty() 조건식 만족 시
    - set.add(Integer.parseInt(current)) 실행
  - 정수 변수 i가 0부터 numbers.length() 전까지 도는 for문 실행
    - !visited[i] 조건식 만족 시
      - visited[i]에 true 저장
      - dfs(numbers, current + numbers.charAt(i)) 실행
      - 다시 visited[i]에 false 저장
- 불리언을 반환하고 정수 변수 num을 매개변수로 하는 isPrime 메소드 정의
  - num < 2 조건식 만족 시
    - false 반환
  - 정수 변수 i가 2부터 i * i가 num이 될 때까지 도는 for문 실행
    - num % i == 0 조건식 만족 시
      - false 리턴
    - true 리턴