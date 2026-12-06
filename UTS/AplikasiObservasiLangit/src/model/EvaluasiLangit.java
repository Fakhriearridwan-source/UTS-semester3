/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author hi
 */
public abstract class EvaluasiLangit {
      private String namaBulanHijriah;
    private int tahunHijriah;
    private String lokasi;

    public EvaluasiLangit(String namaBulanHijriah, int tahunHijriah, String lokasi) {
        setNamaBulanHijriah(namaBulanHijriah);
        setTahunHijriah(tahunHijriah);
        setLokasi(lokasi);
    }

    // Abstract methods (Abstraction & Polymorphism)
    public abstract double hitungSkorKelayakan();
    public abstract String ringkasanHasil();

    // Method berparameter umum untuk menampilkan detail
    public String formatJudul(String kategori) {
        return "[" + kategori + "] " + namaBulanHijriah + " " + tahunHijriah + " H (" + lokasi + ")";
    }

    // Encapsulation: getter & setter dengan validasi
    public String getNamaBulanHijriah() {
        return namaBulanHijriah;
    }

    public void setNamaBulanHijriah(String namaBulanHijriah) {
        if (namaBulanHijriah == null || namaBulanHijriah.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama bulan Hijriah tidak boleh kosong.");
        }
        this.namaBulanHijriah = namaBulanHijriah.trim();
    }

    public int getTahunHijriah() {
        return tahunHijriah;
    }

    public void setTahunHijriah(int tahunHijriah) {
        if (tahunHijriah < 1 || tahunHijriah > 3000) {
            throw new IllegalArgumentException("Tahun Hijriah harus berada pada rentang 1 - 3000.");
        }
        this.tahunHijriah = tahunHijriah;
    }

    public String getLokasi() {
        return lokasi;
    }

    public void setLokasi(String lokasi) {
        if (lokasi == null || lokasi.trim().isEmpty()) {
            throw new IllegalArgumentException("Lokasi pengamatan tidak boleh kosong.");
        }
        this.lokasi = lokasi.trim();
    }
}
