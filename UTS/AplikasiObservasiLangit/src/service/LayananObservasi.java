/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import model.EvaluasiLangit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/**
 *
 * @author hi
 */
public class LayananObservasi {
     private final List<EvaluasiLangit> daftarEvaluasi;

    public LayananObservasi() {
        this.daftarEvaluasi = new ArrayList<>();
    }

    public void tambahEvaluasi(EvaluasiLangit evaluasi) {
        if (evaluasi == null) {
            throw new IllegalArgumentException("Data evaluasi tidak boleh null.");
        }
        daftarEvaluasi.add(evaluasi);
    }

    public List<EvaluasiLangit> getDaftarEvaluasi() {
        return Collections.unmodifiableList(daftarEvaluasi);
    }

    public void tampilkanSemuaEvaluasi() {
        if (daftarEvaluasi.isEmpty()) {
            System.out.println("\nBelum ada data evaluasi yang tersimpan.");
            return;
        }

        System.out.println("\n=== REKAP EVALUASI OBSERVASI LANGIT ===");
        int nomor = 1;
        for (EvaluasiLangit item : daftarEvaluasi) {
            // Polymorphism: memanggil method overriding melalui referensi superclass EvaluasiLangit
            System.out.println(nomor + ". " + item.ringkasanHasil());
            nomor++;
        }
    }

    public double hitungRataRataSkor() {
        if (daftarEvaluasi.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (EvaluasiLangit item : daftarEvaluasi) {
            total += item.hitungSkorKelayakan();
        }
        return Math.round((total / daftarEvaluasi.size()) * 10.0) / 10.0;
    }
}
