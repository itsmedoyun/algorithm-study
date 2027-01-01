import java.io.*;

public class Main {

    public static int colorToInt(String st) {
        int value = 0;
        switch (st) {
            case "black":
                value = 0;
                break;

            case "brown":
                value = 1;
                break;

            case "red":
                value = 2;
                break;
            case "orange":
                value = 3;
                break;

            case "yellow":
                value = 4;
                break;

            case "green":
                value = 5;
                break;
            case "blue":
                value = 6;
                break;

            case "violet":
                value = 7;
                break;

            case "grey":
                value = 8;
                break;

            case "white":
                value = 9;
                break;
        }
        return value;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));

        long value = 0;

        String st = bf.readLine();
        value += StringToInt(st) * 10L;

        st = bf.readLine();
        value += StringToInt(st);

        st = bf.readLine();
        int v = StringToInt(st);
        for(int i = 0; i < v; i++) {
            value *= 10L;
        }

        System.out.print(value);



    }
}