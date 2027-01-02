import java.io.*;
import java.util.*;
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(bf.readLine());
        String answer = "NO";

        int [] counts = new int [4];
        for(int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(bf.readLine());
            String str = st.nextToken();

            switch (str) {
                case "STRAWBERRY":
                    counts[0] += Integer.parseInt(st.nextToken());
                    break;

                case "BANANA":
                    counts[1] += Integer.parseInt(st.nextToken());
                    break;
                case "LIME":
                    counts[2] += Integer.parseInt(st.nextToken());
                    break;
                case "PLUM":
                    counts[3] += Integer.parseInt(st.nextToken());
                    break;
            }
        }
        for(int i = 0; i < 4; i++) {
            if(counts[i] == 5) answer = "YES";
        }

        System.out.println(answer);

    }
}