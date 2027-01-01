import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        String [] DNA = new String[N];
        int count = 0;
        char [] s = new char[M];
        char [] base = {'A', 'C', 'G', 'T'};

        for(int i = 0; i < N; i++) {
            DNA[i] = bf.readLine();
        }

        for(int i = 0; i < M; i++) {

            int j;
            int [] counts = new int[4];

            for(j = 0; j < N; j++) {

                char c = DNA[j].charAt(i);
                if(c == base[0]) counts[0]++;
                else if(c == base[1]) counts[1]++;
                else if(c == base[2]) counts[2]++;
                else counts[3]++;
            }

            int most = 0;
            int max = -1;

            for(int k = 0; k < 4; k++) {
                if(max < counts[k])
                {
                    most = k;
                    max = counts[k];
                }
            }

            count += N - max;
            s[i] = base[most];
        }

        System.out.println(s);
        System.out.print(count);

    }
}