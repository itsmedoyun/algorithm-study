import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));

        long value = 0;
        String st = bf.readLine();
        switch (st) {
            case "black":
                break;

            case "brown":
                value += 1 * 10;
                break;

            case "red":
                value += 2 * 10;
                break;
            case "orange":
                value += 3 * 10;
                break;
            case "yellow":
                value += 4 * 10;
                break;
            case "green":
                value += 5 * 10;
                break;
            case "blue":
                value += 6 * 10;
                break;
            case "violet":
                value += 7 * 10;
                break;
            case "grey":
                value += 8 * 10;
                break;
            case "white":
                value += 9 * 10;
                break;
        }

        st = bf.readLine();
        switch (st) {
            case "black":
                break;

            case "brown":
                value += 1;
                break;

            case "red":
                value += 2;
                break;
            case "orange":
                value += 3;
                break;
            case "yellow":
                value += 4;
                break;
            case "green":
                value += 5;
                break;
            case "blue":
                value += 6;
                break;
            case "violet":
                value += 7;
                break;
            case "grey":
                value += 8;
                break;
            case "white":
                value += 9;
                break;
        }

        st = bf.readLine();
        switch (st) {
            case "black":
                break;

            case "brown":
                value *= 10;
                break;

            case "red":
                value *= 100;
                break;
            case "orange":
                value *= 1000;
                break;
            case "yellow":
                value *= 10000;
                break;
            case "green":
                value *= 100000;
                break;
            case "blue":
                value *= 1000000;
                break;
            case "violet":
                value *= 10000000;
                break;
            case "grey":
                value *= 100000000;
                break;
            case "white":
                value *= 1000000000;
                break;
        }

        System.out.print(value);



    }
}