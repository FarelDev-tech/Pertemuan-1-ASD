public class Film {
    public static double hitungRataFilm(int rating[][], int indeksFilm) {
        double total = 0;
        // Menghitung total rating untuk film tertentu
        for (int i = 0; i < rating.length; i++) {
            total += rating[i][indeksFilm];
        }
        // Kembalian nilai rata-rata fungsi
        return total / rating.length;
    }

    public static double hitungRataPenonton(int rating[][], int indeksPenonton) {
        double total = 0;
        // Menghitung total rating untuk penonton tertentu
        for (int i = 0; i < rating[0].length; i++) {
            total += rating[indeksPenonton][i];
        }
        // Kembalian nilai rata-rata fungsi
        return total / rating[0].length;
    }

    public static void main(String[] args) {
        // Deklarasi dan inisialisasi array 2D untuk menyimpan rating film dari penonton
        double rataTertinggi = 0, rataPenonton;
        int rating[][] = {
            {4, 3, 4, 4},
            {1, 1, 2, 3},
            {1, 2, 3, 4},
        };

        // Rata-rata rating tiap film
        for (int i = 0; i < rating[0].length; i++) {
            System.out.println("Rata-rata rating tiap film " + (i + 1) + ": " + hitungRataFilm(rating, i));
        }
        // Rata-rata rating tiap penonton
        for (int i = 0; i < rating.length; i++) {
            System.out.println("Rata-rata rating tiap penonton " + (i + 1) + ": " + hitungRataPenonton(rating, i));
        }
        // Penonton yang memberi rating rata-rata paling tinggi
        for (int i = 0; i < rating.length; i++) {
            rataPenonton = hitungRataPenonton(rating, i);
            if (rataPenonton > rataTertinggi) {
                rataTertinggi = rataPenonton;   
            }
            // Menampilkan penonton dengan rata-rata tertinggi
            if (rataPenonton == rataTertinggi) {
                System.out.println("Penonton dengan rata-rata tertinggi: Penonton ke-" + (i + 1) + " index ke-" + i + " dengan rata-rata: " + rataTertinggi);
            }
        }
    }
}
