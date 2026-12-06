/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import model.CuacaRukyat;
import model.MetodeHisab;
import service.LayananObservasi;
import java.util.Scanner;

/**
 *
 * @author hi
 */
public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LayananObservasi layanan = new LayananObservasi();

        System.out.println("==========================================");
        System.out.println("       APLIKASI OBSERVASI LANGIT          ");
        System.out.println("==========================================");

        boolean berjalan = true;
        while (berjalan) {
            System.out.println("\n-------- SILAHKAN PILIH TUJUAN ANDA ---------");
            System.out.println("1. Penanggalan Kalender Hijriah (Metode Hisab)");
            System.out.println("2. Ramalan Cuaca (Pertimbangan Rukyatul Hilal)");
            System.out.println("3. Rekap Evaluasi");
            System.out.println("0. Keluar");
            System.out.print("Pilihan Anda: ");

            String pilihan = scanner.nextLine().trim();

            switch (pilihan) {
                case "1":
                    prosesHisab(scanner, layanan);
                    break;
                case "2":
                    prosesCuacaRukyat(scanner, layanan);
                    break;
                case "3":
                    layanan.tampilkanSemuaEvaluasi();
                    if (!layanan.getDaftarEvaluasi().isEmpty()) {
                        System.out.println("Rata-rata Skor Kelayakan: " + layanan.hitungRataRataSkor());
                    }
                    break;
                case "0":
                    System.out.println("Program selesai. Terima kasih.");
                    berjalan = false;
                    break;
                default:
                    System.out.println("Pilihan tidak dikenali. Silakan pilih 1, 2, 3, atau 0.");
            }
        }

        scanner.close();
    }

    private static void prosesHisab(Scanner scanner, LayananObservasi layanan) {
        try {
            System.out.println("\n--- Simulasi Metode Hisab Awal Bulan ---");
            System.out.print("Nama Bulan Hijriah (misal: Ramadhan): ");
            String bulan = scanner.nextLine();

            System.out.print("Tahun Hijriah (misal: 1448): ");
            int tahun = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Lokasi / Kota (misal: Blitar): ");
            String lokasi = scanner.nextLine();

            System.out.print("Tanggal Pengamatan / Ijtima (dd-MM-yyyy, misal: 10-03-2027): ");
            String tanggalMasehi = scanner.nextLine();

            System.out.print("Tinggi Hilal (derajat, misal: 3.5): ");
            double tinggiHilal = Double.parseDouble(scanner.nextLine().trim());

            System.out.print("Elongasi (derajat, misal: 6.4): ");
            double elongasi = Double.parseDouble(scanner.nextLine().trim());

            MetodeHisab hisab = new MetodeHisab(bulan, tahun, lokasi, tinggiHilal, elongasi, tanggalMasehi);
            layanan.tambahEvaluasi(hisab);

            System.out.println("\nHasil Evaluasi:");
            System.out.println(hisab.ringkasanHasil());
        } catch (NumberFormatException e) {
            System.out.println("Input angka tidak valid. Silakan coba lagi.");
        } catch (IllegalArgumentException e) {
            System.out.println("Validasi gagal: " + e.getMessage());
        }
    }

    private static void prosesCuacaRukyat(Scanner scanner, LayananObservasi layanan) {
        try {
            System.out.println("\n--- Evaluasi Cuaca untuk Rukyatul Hilal ---");
            System.out.print("Nama Bulan Hijriah (misal: Syawal): ");
            String bulan = scanner.nextLine();

            System.out.print("Tahun Hijriah (misal: 1448): ");
            int tahun = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Lokasi Titik Rukyat (misal: Pantai Selatan Blitar): ");
            String lokasi = scanner.nextLine();

            System.out.print("Tutupan Awan di Ufuk Barat (0 - 100 %): ");
            int tutupanAwan = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Jarak Pandang / Visibilitas (km, misal: 10.0): ");
            double jarakPandang = Double.parseDouble(scanner.nextLine().trim());

            CuacaRukyat cuaca = new CuacaRukyat(bulan, tahun, lokasi, tutupanAwan, jarakPandang);
            layanan.tambahEvaluasi(cuaca);

            System.out.println("\nHasil Evaluasi:");
            System.out.println(cuaca.ringkasanHasil());
        } catch (NumberFormatException e) {
            System.out.println("Input angka tidak valid. Silakan coba lagi.");
        } catch (IllegalArgumentException e) {
            System.out.println("Validasi gagal: " + e.getMessage());
        }
    }
}
