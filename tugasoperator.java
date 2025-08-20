import java.util.Scanner;

public class tugasoperator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan Nama Barang");
        String barang = input.nextLine();
        System.out.println("Masukkan Harga Barang");
        int harga = input.nextInt();
        System.out.println("Jumlah Barang");
        int jumlah = input.nextInt();
        System.out.println("Masukkan Pembayaran");
        int bayar = input.nextInt();

        int total = jumlah*harga;
        int sisa = bayar-total;

        System.out.println("Harga total: "+total);
        System.out.println("Kembali :"+sisa);



    }
}

    