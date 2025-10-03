/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author Anisa
 */

import Service.Transaksi;
import java.util.Date;

public class Transaction implements Transaksi {
    private static int counter = 1;
    private int idTransaksi;
    private Customer customer;
    private Tiket ticket;
    private Concert concert;
    private Date tanggalTransaksi;

    public Transaction(Customer customer, Tiket ticket, Concert concert) {
        this.idTransaksi = counter++;
        this.customer = customer;
        this.ticket = ticket;
        this.concert = concert;
        this.tanggalTransaksi = new Date();
    }

    public Tiket getTicket() { return ticket; }
    public Customer getCustomer() { return customer; }

    @Override
    public void tampilkanStruk() {
        System.out.println("===== STRUK PEMBELIAN =====");
        System.out.println("Transaksi #" + idTransaksi);
        System.out.println("Customer: " + customer.getNama());
        System.out.println("Konser: " + concert.toString());
        System.out.println("Tiket: " + ticket.getKategori() + " | Rp" + ticket.getHarga());
        System.out.println("Tanggal Transaksi: " + tanggalTransaksi);
        System.out.println("===========================\n");
    }
}