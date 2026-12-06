/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author hi
 */
public class CuacaRukyat extends EvaluasiLangit implements DapatDievaluasi{
     private int tutupanAwanPersen;
    private double jarakPandangKm;

    public CuacaRukyat(String namaBulanHijriah, int tahunHijriah, String lokasi,
                       int tutupanAwanPersen, double jarakPandangKm) {
        super(namaBulanHijriah, tahunHijriah, lokasi);
        setTutupanAwanPersen(tutupanAwanPersen);
        setJarakPandangKm(jarakPandangKm);
    }

    @Override
    public double hitungSkorKelayakan() {
        // Semakin kecil tutupan awan dan semakin besar jarak pandang, semakin baik untuk rukyat
        double skorAwan = ((100.0 - tutupanAwanPersen) / 100.0) * 60.0;
        double skorVisibilitas = Math.min(40.0, Math.max(0.0, (jarakPandangKm / 15.0) * 40.0));
        return Math.round((skorAwan + skorVisibilitas) * 10.0) / 10.0;
    }

    @Override
    public String evaluasiDenganAmbang(double ambangBatas) {
        double skor = hitungSkorKelayakan();
        if (skor >= ambangBatas) {
            return "CUACA MENDUKUNG RUKYAT (Skor: " + skor + " >= " + ambangBatas + ")";
        }
        return "CUACA KURANG MENDUKUNG / TERHALANG (Skor: " + skor + " < " + ambangBatas + ")";
    }

    @Override
    public String ringkasanHasil() {
        return formatJudul("RUKYAT & CUACA")
                + " | Tutupan Awan: " + tutupanAwanPersen + "%"
                + " | Jarak Pandang: " + jarakPandangKm + " km"
                + " | " + evaluasiDenganAmbang(65.0);
    }

    public int getTutupanAwanPersen() {
        return tutupanAwanPersen;
    }

    public void setTutupanAwanPersen(int tutupanAwanPersen) {
        if (tutupanAwanPersen < 0 || tutupanAwanPersen > 100) {
            throw new IllegalArgumentException("Tutupan awan harus antara 0 hingga 100%.");
        }
        this.tutupanAwanPersen = tutupanAwanPersen;
    }

    public double getJarakPandangKm() {
        return jarakPandangKm;
    }

    public void setJarakPandangKm(double jarakPandangKm) {
        if (jarakPandangKm < 0.1 || jarakPandangKm > 100.0) {
            throw new IllegalArgumentException("Jarak pandang harus antara 0.1 hingga 100.0 km.");
        }
        this.jarakPandangKm = jarakPandangKm;
    }
}
