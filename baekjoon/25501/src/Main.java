import java.io.*;
public class Main {
    public static int recursion(String str, int l, int r) {
        if(l >= r) return 1;
        else if (str.charAt(l) != str.charAt(r)) return 1;
        else return 1 + recursion(str, l + 1, r - 1);
    }

    public static int isPalindrome(String str) {
        return recursion(str, 0, str.length() - 1);
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int T = Integer.parseInt(bf.readLine());


        for(int i = 0; i < T; i++) {
            String str = bf.readLine();
            int count = isPalindrome(str);

            if(count == str.length() / 2 + 1) {
                System.out.println("1 " + count);
            }
            else {
                System.out.println("0 " + count);
            }
        }

    }
}