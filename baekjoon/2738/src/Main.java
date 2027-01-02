import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int [][] sum = new int [N][M];

        for(int i = 0; i < 2; i++) {
            for(int j = 0; j < N; j++) {

                st = new StringTokenizer(bf.readLine());
                for(int k = 0; k < M; k++) {
                    sum[j][k] += Integer.parseInt(st.nextToken());
                }
            }
        }

        for(int i = 0; i < N; i++) {
            for(int j = 0; j < M; j++) {
                System.out.print(sum[i][j] + " ");
            }
            System.out.println();
        }
    }
}