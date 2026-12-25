package com.lat_inheritance;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int userChoice;

        Mobil[] mobil = {
                new Mobil("M01", "Toyota Avanza", 350000, 7),
                new Mobil("M02", "Honda Brio", 300000, 5),
                new Mobil("M03", "Toyota Innova", 500000, 7)
        };

        Motor[] motor = {
                new Motor("T01", "Honda Vario", 80000, 125),
                new Motor("T02", "Yamaha NMAX", 120000, 155),
                new Motor("T03", "Honda Beat", 70000, 110)
        };

        do {
            System.out.println("=== RENTAL KENDARAAN ===");
            System.out.println("1. Tampilkan semua kendaraan");
            System.out.println("2. Sewa mobil");
            System.out.println("3. Sewa motor");
            System.out.println("4. Kembalikan kendaraan");
            System.out.println("5. Ubah Tarif kendaraan");
            System.out.println("6. Laporan Pendapatan");
            System.out.println("0. Keluar");
            System.out.print("Pilih Menu: ");
            userChoice = in.nextInt();

            switch (userChoice) {
                case 1:
                    System.out.println();
                    System.out.println("==== DAFTAR KENDARAAN ==== ");
                    for (Mobil m : mobil) {
                        m.tampilkanStatusKendaraan();
                    }
                    for (Motor t : motor) {
                        t.tampilkanStatusKendaraan();
                    }
                    break;

                case 2:
                    String kodeKendaraan, sopir;
                    int lamaSewa;
                    in.nextLine();
                    System.out.println("FORM PENYEWAAN MOBIL");
                    System.out.print("Kode kendaraan: ");
                    kodeKendaraan = in.nextLine();

                    Mobil mobilDipilih = null;
                    for (int i = 0; i < mobil.length; i++) {
                        if (mobil[i].getKode().equalsIgnoreCase(kodeKendaraan)) {
                            mobilDipilih = mobil[i];
                            break;
                        }
                    }
                    if (mobilDipilih == null) {
                        System.out.println("Mobil dengan kode" + kodeKendaraan + " tidak ditemukan");
                    } else if (!mobilDipilih.isTersedia()) {
                        System.out.println("Maaf, mobil tersebut sedang tidak tersedia");
                    } else {
                        System.out.print("Lama Sewa: ");
                        lamaSewa = in.nextInt();
                        in.nextLine();
                        System.out.print("Include Sopir? (Y/n): ");
                        sopir = in.nextLine();
                        boolean pakaiSopir = sopir.equalsIgnoreCase("Y");

                        double biayaDasarMobil = mobilDipilih.hitungBiayaDasar(lamaSewa);
                        double diskonMobil = mobilDipilih.hitungDiskon(lamaSewa);
                        double totalBiayaMobil = mobilDipilih.hitungTotalMobil(lamaSewa, pakaiSopir);

                        System.out.println("=========================================");
                        System.out.println("               STRUK PESANAN             ");
                        System.out.println("=========================================");
                        System.out.println("Merk Mobil  : " + mobilDipilih.getMerek() + "(" + mobilDipilih.getKode() + ")");
                        System.out.println("Lama Sewa   : " + biayaDasarMobil);
                        System.out.println("Pakai Sopir : " + (pakaiSopir? "Ya" : "Tidak"));
                        System.out.println("Biaya Dasar : Rp" + biayaDasarMobil);
                        System.out.println("Diskon      : Rp" + diskonMobil);
                        System.out.println("Total Bayar : Rp" + totalBiayaMobil);
                        
                        mobilDipilih.setTersedia(false);
                        System.out.println("Sewa berhasil! Status mobil telah diubah!");
                        System.out.println("=========================================");

                        System.out.println();
                    }

                    break;
            }

        } while (userChoice != 0);
        in.close();

    }
}