public class Polabilangan {
    public static void main(String[] args) {
        for (int i = 1; i <= 20; i++) {
            if (i == 10 || i == 15) { // skip angka 10 dan 15
                continue;
            } else if (i % 3 == 0) { // kelipatan 3
                System.out.print("#");
            } else if (i % 2 == 0) { // genap
                System.out.print(i);
            } else{ // ganjil
                System.out.print("*");
            }
        }
    }
}