/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author Anisa
 */
import java.util.ArrayList;

public class Customer extends Person {
    private static int counter = 1;
    private int idCustomer;
    private ArrayList<Tiket> tiketSaya = new ArrayList<>();

    public Customer(String nama, String email) {
        super(nama, email);
        this.idCustomer = counter++;
    }

    public int getIdCustomer() { return idCustomer; }

    public void tambahTiket(Tiket t) { tiketSaya.add(t); }
    public void hapusTiket(Tiket t) { tiketSaya.remove(t); }
    public ArrayList<Tiket> getTiketSaya() { return tiketSaya; }

    @Override
    public String toString() {
        return idCustomer + " - " + nama + " (" + email + ")";
    }
}
