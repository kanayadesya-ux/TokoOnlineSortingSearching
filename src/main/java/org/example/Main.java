public class Main {
    public static void main(String[] args) {
        String namaMainan = "Buzz Lightyear";
        int harga = 150000;
        int stok = 10;
        final double PAJAK = 0.11;

        double berat = 0.5;
        char kategori = 'A';
        boolean tersedia = true;

        Integer jumlah = 10;
        Double diskon = 0.1;
        Character kodeMainan = 'B';
        Boolean statusStok = true;

        // Operator Aritmatika
        int totalHarga = harga * jumlah;
        int sisaStok = stok - jumlah;
        int hargaSetelahDiskon = harga - (int)(harga * diskon);
        int hasilBagi = harga / jumlah;
        int sisaPembagian = harga % jumlah;

        System.out.println("Welcome to Andy's Toy Store!");
        System.out.println("Nama Mainan : " + namaMainan);
        System.out.println("Harga       : " + harga);
        System.out.println("Stok        : " + stok);
        System.out.println("Pajak       : " + PAJAK);

        System.out.println("\nData Tipe Primitif:");
        System.out.println("Berat       : " + berat);
        System.out.println("Kategori    : " + kategori);
        System.out.println("Tersedia    : " + tersedia);

        System.out.println("\nData Wrapper Class:");
        System.out.println("Jumlah      : " + jumlah);
        System.out.println("Diskon      : " + diskon);
        System.out.println("Kode Mainan : " + kodeMainan);
        System.out.println("Status Stok : " + statusStok);

        System.out.println("\nPerhitungan Aritmatika:");
        System.out.println("Total Harga          : " + totalHarga);
        System.out.println("Sisa Stok            : " + sisaStok);
        System.out.println("Harga Setelah Diskon : " + hargaSetelahDiskon);
        System.out.println("Hasil Pembagian      : " + hasilBagi);
        System.out.println("Sisa Pembagian       : " + sisaPembagian);
    }
}