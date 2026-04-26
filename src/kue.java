abstract class Kue {
    private String nama;
    private double harga;

    public Kue(String nama, double harga) {
        this.nama = nama;
        this.harga = harga;
    }

    public String getNama() { return nama; }
    public double getHarga() { return harga; }

    public abstract double hitungHarga();

    @Override
    public String toString() {
        return String.format("Nama: %-15s | Harga Dasar: Rp%,10.2f", nama, harga);
    }
}


class KuePesanan extends Kue {
    private double berat;

    public KuePesanan(String nama, double harga, double berat) {
        super(nama, harga);
        this.berat = berat;
    }

    public double getBerat() { return berat; }

    @Override
    public double hitungHarga() {
        return getHarga() * berat;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Berat: %.1f kg | Jenis: Kue Pesanan", berat);
    }
}


class KueJadi extends Kue {
    private double jumlah;

    public KueJadi(String nama, double harga, double jumlah) {
        super(nama, harga);
        this.jumlah = jumlah;
    }

    public double getJumlah() { return jumlah; }

    @Override
    public double hitungHarga() {
        return getHarga() * jumlah * 2;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Jumlah: %.0f biji | Jenis: Kue Jadi", jumlah);
    }
}