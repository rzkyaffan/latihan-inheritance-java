# Latihan Java: Inheritance

## Studi Kasus: Sistem Rental Kendaraan

Sebuah usaha rental menyewakan mobil dan motor. Pemiliknya masih mencatat transaksi secara manual dan ingin dibuatkan program berbasis console untuk mengelola data kendaraan, penyewaan, pengembalian, dan pendapatan.

## Konsep yang Dilatih

- Variabel, tipe data, dan operator
- Input dengan `Scanner`
- Percabangan `if-else` dan `switch-case`
- Perulangan `for`, `while`, dan `do-while`
- Array of object
- Method `void` dan method dengan nilai kembali
- Class, object, dan constructor
- Encapsulation (setter dan getter)
- Inheritance (`extends`, `super`, `protected`)

## Batasan

Latihan ini belum menggunakan polimorfisme. Karena itu:

- Tidak perlu method overriding maupun overloading.
- Jangan menyimpan object `Mobil` atau `Motor` ke dalam variabel atau array bertipe `Kendaraan`.
- Gunakan array terpisah: `Mobil[]` dan `Motor[]`.
- Tidak perlu abstract class atau interface.

## Struktur Class

### 1. Kendaraan (superclass)

Atribut (`private`):

| Atribut | Tipe | Keterangan |
|---|---|---|
| kode | String | Kode unik kendaraan |
| merek | String | Nama kendaraan |
| tarifPerHari | double | Harus lebih dari 0 |
| tersedia | boolean | Bernilai `true` saat object dibuat |

Method:

- Constructor dengan parameter `kode`, `merek`, dan `tarifPerHari`
- Getter untuk semua atribut
- Setter untuk `tarifPerHari` (dengan validasi) dan `tersedia`
- `double hitungBiayaDasar(int lamaSewa)`: tarif per hari dikali lama sewa
- `double hitungDiskon(int lamaSewa)`: dihitung dari biaya dasar
- `void tampilkanInfo()`: menampilkan seluruh data kendaraan

Aturan diskon:

| Lama sewa | Diskon |
|---|---|
| 1 sampai 2 hari | 0% |
| 3 sampai 6 hari | 5% |
| 7 hari atau lebih | 10% |

### 2. Mobil (subclass dari Kendaraan)

Atribut tambahan:

- `int jumlahKursi`

Method:

- Constructor yang memanggil `super(...)`
- Getter `jumlahKursi`
- `double hitungTotalMobil(int lamaSewa, boolean pakaiSupir)`
- `void tampilkanMobil()`: memanggil `tampilkanInfo()`, lalu menampilkan jumlah kursi

Biaya supir adalah Rp150.000 per hari.

### 3. Motor (subclass dari Kendaraan)

Atribut tambahan:

- `int kapasitasMesin` (dalam cc)

Method:

- Constructor yang memanggil `super(...)`
- Getter `kapasitasMesin`
- `double hitungTotalMotor(int lamaSewa, int helmTambahan)`
- `void tampilkanMotor()`: memanggil `tampilkanInfo()`, lalu menampilkan kapasitas mesin

Biaya helm tambahan adalah Rp10.000 per helm per hari. Jumlah helm tambahan hanya boleh 0 atau 1.

Rumus total untuk kedua subclass:

```
total = biaya dasar - diskon + biaya tambahan
```

### 4. Main

Siapkan data awal berikut di dalam array.

| Kode | Jenis | Merek | Tarif per hari | Keterangan |
|---|---|---|---|---|
| M01 | Mobil | Toyota Avanza | 350000 | 7 kursi |
| M02 | Mobil | Honda Brio | 300000 | 5 kursi |
| M03 | Mobil | Toyota Innova | 500000 | 7 kursi |
| T01 | Motor | Honda Vario | 80000 | 125 cc |
| T02 | Motor | Yamaha NMAX | 120000 | 155 cc |
| T03 | Motor | Honda Beat | 70000 | 110 cc |

## Menu Program

Tampilkan menu berikut secara berulang menggunakan `do-while` sampai pengguna memilih keluar.

```
=== RENTAL KENDARAAN ===
1. Tampilkan semua kendaraan
2. Sewa mobil
3. Sewa motor
4. Kembalikan kendaraan
5. Ubah tarif kendaraan
6. Laporan pendapatan
0. Keluar
Pilih menu:
```

## Ketentuan Fitur

1. **Tampilkan semua kendaraan.** Tampilkan daftar mobil dan motor beserta statusnya (Tersedia atau Disewa).
2. **Sewa mobil.** Minta kode, lama sewa, dan pilihan supir. Tampilkan rincian biaya, lalu ubah status mobil.
3. **Sewa motor.** Minta kode, lama sewa, dan jumlah helm tambahan. Tampilkan rincian biaya, lalu ubah status motor.
4. **Kembalikan kendaraan.** Cari kendaraan berdasarkan kode di kedua array, lalu ubah statusnya menjadi tersedia.
5. **Ubah tarif.** Cari kendaraan berdasarkan kode, lalu ubah tarifnya melalui setter.
6. **Laporan pendapatan.** Tampilkan jumlah transaksi, total pendapatan, dan jumlah kendaraan yang sedang disewa.

## Validasi

Program harus menampilkan pesan yang sesuai jika:

- Pilihan menu tidak tersedia
- Kode kendaraan tidak ditemukan
- Kendaraan yang dipilih sedang disewa
- Kendaraan yang dikembalikan tidak sedang disewa
- Lama sewa kurang dari 1 hari
- Jumlah helm tambahan bukan 0 atau 1
- Tarif baru kurang dari atau sama dengan 0

Pencarian kode tidak membedakan huruf besar dan kecil.

## Contoh Perhitungan

Gunakan contoh ini untuk memeriksa hasil program.

**Transaksi 1:** M01 disewa 4 hari dengan supir.

```
Biaya dasar  : Rp1.400.000
Diskon (5%)  : Rp70.000
Biaya supir  : Rp600.000
Total        : Rp1.930.000
```

**Transaksi 2:** T01 disewa 7 hari dengan 1 helm tambahan.

```
Biaya dasar  : Rp560.000
Diskon (10%) : Rp56.000
Biaya helm   : Rp70.000
Total        : Rp574.000
```

**Laporan setelah kedua transaksi:**

```
Jumlah transaksi        : 2
Total pendapatan        : Rp2.504.000
Kendaraan sedang disewa : 2
```

## Tantangan Tambahan (Opsional)

1. Simpan riwayat transaksi dalam array berukuran maksimal 50, lalu tampilkan di menu laporan.
2. Tambahkan menu untuk menambah mobil atau motor baru. Perhatikan kapasitas array.
3. Urutkan daftar mobil berdasarkan tarif termurah menggunakan bubble sort.
4. Tangani input huruf pada bagian yang seharusnya angka.

## Kriteria Penilaian

| Aspek | Bobot |
|---|---|
| Penerapan inheritance | 30% |
| Encapsulation | 20% |
| Array dan perulangan | 20% |
| Kebenaran fitur dan perhitungan | 20% |
| Validasi dan kerapian kode | 10% |