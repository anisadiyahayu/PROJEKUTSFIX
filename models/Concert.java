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

public class Concert {
    private static int counter = 1;
    private int idConcert;
    private String namaKonser;
    private String tanggal;
    private String venue;
    private ArrayList<Tiket> listTiket = new ArrayList<>();

    public Concert(String namaKonser, String tanggal, String venue) {
        this.idConcert = counter++;
        this.namaKonser = namaKonser;
        this.tanggal = tanggal;
        this.venue = venue;
    }

    public int getIdConcert() { return idConcert; }
    public ArrayList<Tiket> getListTiket() { return listTiket; }
    public void tambahTiket(Tiket t) { listTiket.add(t); }

    @Override
    public String toString() {
        return idConcert + ". " + namaKonser + " | " + tanggal + " | " + venue;
    }
}
