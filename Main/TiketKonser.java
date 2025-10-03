/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

/**
 *
 * @author Anisa
 */

import models.*;
import Service.*;
import java.util.*;

public class TiketKonser {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Concert> konserList = new ArrayList<>();
    static ArrayList<Customer> customerList = new ArrayList<>();
    static ArrayList<Transaction> transaksiList = new ArrayList<>();

    public static void main(String[] args) {
        int pilihan;
        do {
            System.out.println("\n=== SISTEM TIKET KONSER K-POP ===");
            System.out.println("1. Login Admin");
            System.out.println("2. Login Customer");
            System.out.println("3. Registrasi Customer");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt(); sc.nextLine();

            switch (pilihan) {
                case 1 -> loginAdmin();
                case 2 -> loginCustomer();
                case 3 -> tambahCustomer();
                case 4 -> System.out.println("Terima kasih! Sampai jumpa.");
                default -> System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 4);
    }

    // ================= MENU LOGIN =================

    static void loginAdmin() {
        System.out.print("Username: ");
        String user = sc.nextLine();
        System.out.print("Password: ");
        String pass = sc.nextLine();

        if (user.equals("admin") && pass.equals("123")) {
            System.out.println("Login Admin berhasil!\n");
            menuAdmin();
        } else {
            System.out.println("Username/password salah.");
        }
    }

    static void menuAdmin() {
        int pilih;
        do {
            System.out.println("\n=== MENU ADMIN ===");
            System.out.println("1. Tambah Konser");
            System.out.println("2. Lihat Daftar Konser");
            System.out.println("3. Lihat History Penjualan Tiket");
            System.out.println("4. Logout");
            System.out.print("Pilih menu: ");
            pilih = sc.nextInt(); sc.nextLine();

            switch (pilih) {
                case 1 -> tambahKonser();
                case 2 -> lihatKonser();
                case 3 -> lihatHistory();
                case 4 -> System.out.println("Logout berhasil!");
                default -> System.out.println("Pilihan tidak valid.");
            }
        } while (pilih != 4);
    }

    static void loginCustomer() {
        System.out.print("Masukkan ID Customer: ");
        int idC = sc.nextInt(); sc.nextLine();

        Customer cust = customerList.stream()
                .filter(c -> c.getIdCustomer() == idC)
                .findFirst().orElse(null);

        if (cust == null) {
            System.out.println("Customer tidak ditemukan. Silakan registrasi dulu.");
            return;
        }

        System.out.println("Login berhasil! Selamat datang, " + cust.getNama());
        menuCustomer(cust);
    }

    static void menuCustomer(Customer cust) {
        int pilih;
        do {
            System.out.println("\n=== MENU CUSTOMER ===");
            System.out.println("1. Beli Tiket");
            System.out.println("2. Lihat Daftar Konser");
            System.out.println("3. Lihat Tiket Saya");
            System.out.println("4. Lucky Draw (VIP Only)");
            System.out.println("5. Refund Tiket");
            System.out.println("6. Logout");
            System.out.print("Pilih menu: ");
            pilih = sc.nextInt(); sc.nextLine();

            switch (pilih) {
                case 1 -> beliTiketUntukCustomer(cust);
                case 2 -> lihatKonser();
                case 3 -> lihatTiketSaya(cust);
                case 4 -> luckyDrawCustomer(cust);
                case 5 -> refundTiketCustomer(cust);
                case 6 -> System.out.println("Logout berhasil!");
                default -> System.out.println("Pilihan tidak valid.");
            }
        } while (pilih != 6);
    }

    // ================= FUNGSI ADMIN =================

    static void tambahKonser() {
        System.out.print("Nama konser: ");
        String nama = sc.nextLine();
        System.out.print("Tanggal konser: ");
        String tanggal = sc.nextLine();
        System.out.print("Venue: ");
        String venue = sc.nextLine();
        Concert c = new Concert(nama, tanggal, venue);

        // contoh tiket default
        c.tambahTiket(new VIPTiket(2500000));
        c.tambahTiket(new Tiket("CAT 1", 2000000));
        c.tambahTiket(new Tiket("CAT 2", 1500000));
        c.tambahTiket(new Tiket("Tribun", 1000000));

        konserList.add(c);
        System.out.println("Konser berhasil ditambahkan!\n");
    }

    static void lihatKonser() {
        if (konserList.isEmpty()) System.out.println("Belum ada konser.");
        else konserList.forEach(System.out::println);
    }

    static void lihatHistory() {
        if (transaksiList.isEmpty()) System.out.println("Belum ada transaksi.");
        else transaksiList.forEach(Transaction::tampilkanStruk);
    }

    // ================= FUNGSI CUSTOMER =================

    static void tambahCustomer() {
        System.out.print("Nama customer: ");
        String nama = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        Customer c = new Customer(nama, email);
        customerList.add(c);
        System.out.println("Registrasi berhasil! ID Customer kamu adalah: " + c.getIdCustomer());
    }

    static void beliTiketUntukCustomer(Customer cust) {
        if (konserList.isEmpty()) {
            System.out.println("Belum ada konser tersedia.");
            return;
        }
        lihatKonser();
        System.out.print("Pilih konser (ID): ");
        int idK = sc.nextInt(); sc.nextLine();
        Concert konser = konserList.stream().filter(k -> k.getIdConcert() == idK).findFirst().orElse(null);
        if (konser == null) { System.out.println("Konser tidak ditemukan."); return; }

        System.out.println("Daftar tiket: ");
        for (Tiket t : konser.getListTiket()) {
            t.tampilkanDetail(); // Polymorphism
        }
        System.out.print("Pilih tiket (ID): ");
        int idT = sc.nextInt(); sc.nextLine();
        Tiket t = konser.getListTiket().stream().filter(x -> x.getIdTiket() == idT).findFirst().orElse(null);
        if (t == null || t.isTerjual()) { System.out.println("Tiket tidak tersedia."); return; }

        t.setTerjual(true);
        cust.tambahTiket(t);
        Transaction tr = new Transaction(cust, t, konser);
        transaksiList.add(tr);
        tr.tampilkanStruk();
    }

    static void lihatTiketSaya(Customer cust) {
        if (cust.getTiketSaya().isEmpty()) {
            System.out.println("Kamu belum punya tiket.");
        } else {
            System.out.println("=== Tiket " + cust.getNama() + " ===");
            cust.getTiketSaya().forEach(Tiket::tampilkanDetail);
        }
    }

    static void luckyDrawCustomer(Customer cust) {
        boolean punyaVIP = cust.getTiketSaya().stream()
                .anyMatch(t -> t.getKategori().equalsIgnoreCase("VIP"));
        if (!punyaVIP) { 
            System.out.println("Lucky Draw hanya untuk pemilik tiket VIP!"); 
            return; 
        }

        String[] hadiah = {"Hi-Touch", "Soundcheck Pass", "Free Merchandise", "Photo Card Set"};
        Random r = new Random();
        System.out.println("Selamat " + cust.getNama() + "! Kamu mendapatkan: " + hadiah[r.nextInt(hadiah.length)]);
    }

    static void refundTiketCustomer(Customer cust) {
        if (cust.getTiketSaya().isEmpty()) { 
            System.out.println("Kamu belum punya tiket."); 
            return; 
        }

        System.out.println("Tiket yang kamu miliki:");
        cust.getTiketSaya().forEach(Tiket::tampilkanDetail);
        System.out.print("Masukkan ID tiket untuk refund: ");
        int idT = sc.nextInt(); sc.nextLine();
        Tiket tiketRefund = cust.getTiketSaya().stream().filter(t -> t.getIdTiket() == idT).findFirst().orElse(null);

        if (tiketRefund == null) { System.out.println("Tiket tidak ditemukan."); return; }

        tiketRefund.setTerjual(false);
        cust.hapusTiket(tiketRefund);
        System.out.println("Refund berhasil. Tiket kembali tersedia!");
    }
}
