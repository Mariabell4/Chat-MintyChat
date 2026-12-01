package com.example.mintychat;

public class PesanItem {
    private final String teks;
    private final boolean dikirimSaya;

    public PesanItem(String teks, boolean dikirimSaya) {
        this.teks = teks;
        this.dikirimSaya = dikirimSaya;
    }

    public String getTeks() {
        return teks;
    }

    public boolean isDikirimSaya() {
        return dikirimSaya;
    }
}
