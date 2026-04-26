public class MainKue {
    
    public static String repeat(String s, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(s);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        String[] namakue = {
            "Brownies", "Donat", "Kue Lapis", "Bolu", "Kue Nastar",
            "Kue Putri Salju", "Kue Kastengel", "Kue Lidah Kucing", "Kue Sagu Keju", "Kue Semprit",
            "Kue Kacang", "Kue Lumpur", "Klepon", "Onde-onde", "Cucur",
            "Apem", "Serabi", "Dadar Gulung", "Bika Ambon", "Pancong"
        };

        Kue[] datarkue = new Kue[namakue.length];

        for (int i = 0; i < namakue.length; i++) {
            if (i % 2 == 0) {
                datarkue[i] = new KuePesanan(namakue[i], 20000, i + 1);
            } else {
                datarkue[i] = new KueJadi(namakue[i], 5000, (i + 1) * 2); 
            }
        }

        double totalHargaPesanan = 0, totalHargaJadi = 0;
        double totalBeratPesanan = 0, totalJumlahJadi = 0;
        Kue kueTermahal = null;

        System.out.println("\n" + repeat("=", 64));
        System.out.println("           DAFTAR KUE PESANAN           ");
        System.out.println(repeat("-", 64));

        for (Kue k : datarkue) {
            if (k instanceof KuePesanan) {
                System.out.println(k);
                double hargaAkhir = k.hitungHarga();
                totalHargaPesanan += hargaAkhir;
                totalBeratPesanan += ((KuePesanan) k).getBerat();

                if (kueTermahal == null || hargaAkhir > kueTermahal.hitungHarga()) {
                    kueTermahal = k;
                }
            }
        }

        System.out.println("\n" + repeat("=", 64));
        System.out.println("           DAFTAR KUE JADI              ");
        System.out.println(repeat("-", 64));

        for (Kue k : datarkue) {
            if (k instanceof KueJadi) {
                System.out.println(k);
                double hargaAkhir = k.hitungHarga();
                totalHargaJadi += hargaAkhir;
                totalJumlahJadi += ((KueJadi) k).getJumlah();

                if (kueTermahal == null || hargaAkhir > kueTermahal.hitungHarga()) {
                    kueTermahal = k;
                }
            }
        }

        double totalHargaSemua = totalHargaPesanan + totalHargaJadi;

        System.out.println("\n" + repeat("=", 64));
        System.out.println("           INFORMASI SEMUA KUE          ");
        System.out.println(repeat("-", 64));
        System.out.printf("Total Harga Semua Kue        : Rp%,15.2f\n", totalHargaSemua);
        System.out.printf("Total Harga Kue Pesanan      : Rp%,15.2f\n", totalHargaPesanan);
        System.out.printf("Total Berat Pesanan          : %,15.2f kg\n", totalBeratPesanan);
        System.out.println(repeat("-", 64));
        System.out.printf("Total Harga Kue Jadi         : Rp%,15.2f\n", totalHargaJadi);
        System.out.printf("Total Jumlah Kue Jadi        : %,15.0f biji\n", totalJumlahJadi);
        System.out.println(repeat("-", 64));
        System.out.println("KUE DENGAN HARGA AKHIR TERBESAR:");
        System.out.println(kueTermahal);
        System.out.printf(">> Total Bayar: Rp%,.2f\n", kueTermahal.hitungHarga());
        System.out.println(repeat("=", 64));
    }
}
