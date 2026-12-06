```
# Aplikasi Observasi Langit (Simulasi Hisab & Cuaca Rukyatul Hilal)
```

```
Aplikasi berbasis konsol (CLI) yang dibangun menggunakan bahasa pemrograman Java
untuk memenuhi tugas Ujian Tengah Semester (UTS) mata kuliah Pemrograman
Berorientasi Objek (PBO).
```

# `## Deskripsi Aplikasi` 

```
**Aplikasi Observasi Langit** menggabungkan dua pendekatan utama dalam
pengamatan awal bulan Hijriah:
```

```
1. **Metode Hisab:** Mensimulasikan evaluasi posisi hilal berdasarkan parameter
astronomis (tinggi hilal, elongasi, dan tanggal pengamatan Masehi) untuk
menentukan status kelayakan kriteria serta perkiraan jatuh tanggal awal bulan
Hijriah.
```

```
2. **Ramalan Cuaca (Pertimbangan Rukyatul Hilal):** Mengevaluasi kondisi
atmosfer di titik pengamatan (persentase tutupan awan di ufuk barat dan jarak
pandang/visibilitas) sebagai bahan pertimbangan sebelum melakukan pengamatan
visual secara langsung.
```

```
> **Catatan:** Perhitungan hisab dan perkiraan tanggal di dalam aplikasi ini
merupakan simulasi logika pemrograman untuk keperluan akademik, bukan penetapan
resmi awal bulan Hijriah.
```

# `## Fitur Utama` 

```
1. **Penanggalan Kalender Hijriah (Metode Hisab):** Input bulan/tahun Hijriah,
lokasi, tanggal pengamatan (`dd-MM-yyyy`), tinggi hilal, dan elongasi untuk
menghitung skor kelayakan serta perkiraan jatuh tanggal awal bulan.
```

```
2. **Evaluasi Cuaca Rukyatul Hilal:** Input lokasi titik rukyat, tutupan awan
(`0–100%`), dan jarak pandang (`km`) untuk menilai apakah cuaca mendukung
pengamatan visual.
```

```
3. **Rekap Evaluasi & Rata-Rata Skor:** Menampilkan seluruh riwayat evaluasi
(baik Hisab maupun Cuaca Rukyat) yang telah dilakukan beserta rata-rata skor
kelayakannya.
```

```
4. **Validasi Input:** Menjaga agar input angka, format tanggal, maupun rentang
nilai tetap valid tanpa membuat program berhenti mendadak (*crash*).
```

```
## Struktur Package
```text
src/
└── com/fakhrie/observasilangit/
    ├── model/
    │   ├── DapatDievaluasi.java   (Interface)
    │   ├── EvaluasiLangit.java    (Abstract Class / Superclass)
    │   ├── MetodeHisab.java       (Subclass 1)
    │   └── CuacaRukyat.java       (Subclass 2)
    ├── service/
    │   └── LayananObservasi.java  (Pengelola data & polymorphism)
    └── main/
        └── Main.java              (Menu utama & interaksi konsol)
```

