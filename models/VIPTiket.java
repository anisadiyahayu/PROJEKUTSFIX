/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author Anisa
 */
public class VIPTiket extends Tiket {
    public VIPTiket(double harga) {
        super("VIP", harga);
    }

    @Override
    public void tampilkanDetail() {
        System.out.println("VIP Tiket (Benefit: Hi-Touch, Soundcheck) | Rp" + getHarga());
    }
}
