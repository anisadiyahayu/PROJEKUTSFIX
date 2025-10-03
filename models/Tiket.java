/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author Anisa
 */
public class Tiket {
    private static int counter = 1;
    private int idTiket;
    private String kategori;
    private double harga;
    private boolean terjual;

    // Konstruktor utama
    public Tiket(String kategori, double harga) {
        this.idTiket = counter++;
        this.kategori = kategori;
        this.harga = harga;
        this.terjual = false;
    }

    // Konstruktor overloading
    public Tiket(String kategori) {
        this(kategori, 0);
    }

    public int getIdTiket() { return idTiket; }
    public String getKategori() { return kategori; }
    public double getHarga() { return harga; }
    public boolean isTerjual() { return terjual; }
    public void setTerjual(boolean terjual) { this.terjual = terjual; }

    public void tampilkanDetail() {
        System.out.println("Tiket ID:" + idTiket + " | " + kategori + " | Rp" + harga +
                " | " + (terjual ? "Terjual" : "Tersedia"));
    }
}
