package PG.level1._389478;

public class PG389478{
    public int solution(int n, int w, int num) {
        int h = (n + w - 1) / w;
        int[][] arr = new int[h][w];

        int targetRow = 0;
        int targetCol = 0;

        for(int i = 0; i < n; i++){
            int row = i / w;
            int col = i % w;

            if(row % 2 == 1){
                col = w - 1 - col;
            }

            arr[row][col] = i + 1;

            if(i + 1 == num){
                targetRow = row;
                targetCol = col;
            }
        }

        int answer = 0;

        for(int i = targetRow; i < h; i++){
            if(arr[i][targetCol] != 0 ){ // 빈공간 제외
                answer++;
            }
        }

        return answer;
    }
}