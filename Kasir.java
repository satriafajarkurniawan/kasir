import java.util.Scanner;

public class Kasir{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Data film
        String[] films = {
            "Dilan 1990",
            "Man in Love",
            "Lala LAND",
            "365 Days of Summer"
        };
        
        // Header
        System.out.println("=== SELAMAT DATANG DI BIOSKOP GPT XXI ===\n");
        System.out.println("Daftar Film Hari Ini:");
        for (int i = 0; i < films.length; i++) {
            System.out.println((i + 1) + ". " + films[i]);
        }
        System.out.println();
        
        // Input pilihan film
        System.out.print("Pilih nomor film yang ingin ditonton: ");
        int filmChoice = input.nextInt();
        String selectedFilm = films[filmChoice - 1];
        
        // Input jumlah tiket
        System.out.print("Masukkan jumlah tiket yang ingin dipesan: ");
        int ticketQty = input.nextInt();
        input.nextLine(); // Clear buffer
        
        // Input nama pemesan
        System.out.print("Masukkan nama pemesan: ");
        String name = input.nextLine();
        
        // Input metode pembayaran
        System.out.print("Pilih metode pembayaran (Cash / E-Wallet / Debit): ");
        String paymentMethod = input.nextLine();
        
        // Hitung total
        int pricePerTicket = 45000;
        int totalPrice = pricePerTicket * ticketQty;
        
        // Tampilkan struk
        System.out.println("\n===== STRUK PEMESANAN TIKET BIOSKOP =====");
        System.out.println("Nama Pemesan       : " + name);
        System.out.println("Film Ditonton      : " + selectedFilm);
        System.out.println("Jumlah Tiket       : " + ticketQty);
        System.out.println("Harga per Tiket    : Rp" + pricePerTicket);
        System.out.println("Total Bayar        : Rp" + totalPrice);
        System.out.println("Metode Pembayaran  : " + paymentMethod);
        System.out.println("=========================================");
        System.out.println("\nTerima kasih sudah memesan tiket di GPT XXI!");
        System.out.println("Selamat menonton ");
        
        input.close();
    }
}