/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 *
 * @author hi
 */
public class MetodeHisab extends EvaluasiLangit implements DapatDievaluasi {
     private static final DateTimeFormatter FORMAT_TANGGAL = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private double tinggiHilalDerajat;
    private double elongasiDerajat;
    private LocalDate tanggalPengamatanMasehi;

    public MetodeHisab(String namaBulanHijriah, int tahunHijriah, String lokasi,double tinggiHilalDerajat, double elongasiDerajat, String tanggalMasehiStr) {
        super(namaBulanHijriah, tahunHijriah, lokasi);
        setTinggiHilalDerajat(tinggiHilalDerajat);
        setElongasiDerajat(elongasiDerajat);
        setTanggalPengamatanMasehi(tanggalMasehiStr);
    }

    @Override
    public double hitungSkorKelayakan() {
        double skorTinggi = Math.min(50.0, Math.max(0.0, (tinggiHilalDerajat / 5.0) * 50.0));
        double skorElongasi = Math.min(50.0, Math.max(0.0, (elongasiDerajat / 8.0) * 50.0));
        return Math.round((skorTinggi + skorElongasi) * 10.0) / 10.0;
    }

    @Override
    public String evaluasiDenganAmbang(double ambangBatas) {
        double skor = hitungSkorKelayakan();
        if (skor >= ambangBatas) {
            return "MEMENUHI KRITERIA HISAB (Skor: " + skor + " >= " + ambangBatas + ")";
        }
        return "BELUM MEMENUHI KRITERIA HISAB (Skor: " + skor + " < " + ambangBatas + ")";
    }

    public LocalDate perkiraanJatuhTanggal(double ambangBatas) {
        if (hitungSkorKelayakan() >= ambangBatas) {
            return tanggalPengamatanMasehi.plusDays(1);
        }
        return tanggalPengamatanMasehi.plusDays(2);
    }

    @Override
    public String ringkasanHasil() {
        double ambang = 60.0;
        LocalDate perkiraan = perkiraanJatuhTanggal(ambang);
        return formatJudul("HISAB")
                + " | Tinggi Hilal: " + tinggiHilalDerajat + "°"
                + " | Elongasi: " + elongasiDerajat + "°"
                + " | " + evaluasiDenganAmbang(ambang)
                + " | Perkiraan Awal Bulan (Simulasi): " + perkiraan.format(FORMAT_TANGGAL);
    }

    public double getTinggiHilalDerajat() {
        return tinggiHilalDerajat;
    }

    public void setTinggiHilalDerajat(double tinggiHilalDerajat) {
        if (tinggiHilalDerajat < -10.0 || tinggiHilalDerajat > 45.0) {
            throw new IllegalArgumentException("Tinggi hilal harus antara -10.0° hingga 45.0°.");
        }
        this.tinggiHilalDerajat = tinggiHilalDerajat;
    }

    public double getElongasiDerajat() {
        return elongasiDerajat;
    }

    public void setElongasiDerajat(double elongasiDerajat) {
        if (elongasiDerajat < 0.0 || elongasiDerajat > 60.0) {
            throw new IllegalArgumentException("Elongasi harus antara 0.0° hingga 60.0°.");
        }
        this.elongasiDerajat = elongasiDerajat;
    }

    public LocalDate getTanggalPengamatanMasehi() {
        return tanggalPengamatanMasehi;
    }

    public void setTanggalPengamatanMasehi(String tanggalMasehiStr) {
        if (tanggalMasehiStr == null || tanggalMasehiStr.trim().isEmpty()) {
            throw new IllegalArgumentException("Tanggal Masehi tidak boleh kosong.");
        }
        try {
            this.tanggalPengamatanMasehi = LocalDate.parse(tanggalMasehiStr.trim(), FORMAT_TANGGAL);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Format tanggal harus dd-MM-yyyy (contoh: 10-03-2027).");
        }
    }
}
