import java.io.*;
import java.util.StringTokenizer;

public class Main {

    public static int calculateDistance(String st1, String st2, String st3) {
        int count = 0;

        for(int i = 0; i < 4; i++) {
            if(st1.charAt(i) != st2.charAt(i)) count++;
        }
        for(int i = 0; i < 4; i++) {
            if(st1.charAt(i) != st3.charAt(i)) count++;
        }
        for(int i = 0; i < 4; i++) {
            if(st2.charAt(i) != st3.charAt(i)) count++;
        }

        return count;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(bf.readLine());

        for(int i = 0; i < T; i++) {

            int N = Integer.parseInt(bf.readLine());
            if(N >= 33) {
                bf.readLine();
                System.out.println(0);
                continue;
            }
            else {
                String [] MBTI = new String[N];
                int shortest_distance = Integer.MAX_VALUE;
                StringTokenizer st = new StringTokenizer(bf.readLine());
                for(int j = 0; j < N; j++) {
                    MBTI[j] = st.nextToken();
                }

                for(int k = 0; k < N - 2; k++) {
                    for(int l = k + 1; l < N - 1; l++) {
                        for(int n = l + 1; n < N; n++) {
                            int distance = calculateDistance(MBTI[k], MBTI[l], MBTI[n]);
                            if(shortest_distance > distance) shortest_distance = distance;
                        }

                    }
                }

                System.out.println(shortest_distance);
            }

        }
    }
}