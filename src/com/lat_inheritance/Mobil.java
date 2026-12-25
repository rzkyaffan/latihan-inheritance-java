package com.lat_inheritance;

public class Mobil extends Kendaraan {
    private int jumlahKursi;
    Mobil(String kode, String merek, double tarifPerHari, int jumlahKursi){
        super(kode, merek, tarifPerHari);
        this.jumlahKursi = jumlahKursi;
    }

    //Getter
    public int getJumlahKursi(){
        return this.jumlahKursi;
    }

    public double hitungTotalMobil(int lamaSewa, boolean pakaiSupir){
        double total = hitungBiayaDasar(lamaSewa) - hitungDiskon(lamaSewa);
        if(pakaiSupir){
            return total + (150000 * lamaSewa);
        }else{
            return total;
        }
    }

    @Override 
    public void tampilkanStatusKendaraan(){
        System.out.println("Jenis Kendaraan: Mobil");
        super.tampilkanStatusKendaraan();
    }
}
