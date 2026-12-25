package com.lat_inheritance;

public class Kendaraan {
    private String kode;
    private String merek;
    private double tarifPerHari;
    private boolean tersedia = true;

    Kendaraan(String kode, String merek, double tarifPerHari){
        this.kode = kode;
        this.merek = merek;
        this.tarifPerHari = tarifPerHari;
    }

    //Getter 
    public String getMerek(){
        return this.merek;
    }

    public String getKode(){
        return this.kode;
    }

    public double getTarifPerHari(){
        return this.tarifPerHari;
    }

    public boolean isTersedia(){
        return this.tersedia;
    }

    //Setter 
    public void setTarifPerHari(double tarifPerHari){
        if(tarifPerHari > 0){
            this.tarifPerHari = tarifPerHari;
        }else{
            System.out.println("Tarif harus lebih dari 0");
        }
    }

    public void setTersedia(boolean tersedia){
        this.tersedia = tersedia;
    }

    //Function
    public double hitungBiayaDasar(int lamaSewa){
        return tarifPerHari * lamaSewa;
    }

    public double hitungDiskon(int lamaSewa){
        if(lamaSewa >= 1 && lamaSewa <= 2){
            return tarifPerHari;
        }else if(lamaSewa >= 3 && lamaSewa <= 6){
            return tarifPerHari * 0.05;
        } else {
            return tarifPerHari * 0.1;
        }
    }

    public void tampilkanStatusKendaraan(){
        System.out.println("Kode Kendaraan: " +this.kode);
        System.out.println("Merek Kendaraan: " +this.merek);
        System.out.println("Status Kendaraan: " + (isTersedia() ? "Tersedia" : "Disewa"));
        System.out.println();
    }

    

}
