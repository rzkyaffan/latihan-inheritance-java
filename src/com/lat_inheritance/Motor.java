package com.lat_inheritance;

public class Motor extends Kendaraan{
    private int kapasitasMesin;
    Motor(String kode, String merek, double tarifPerHari, int kapasitasMesin){
        super(kode, merek,tarifPerHari);
        this.kapasitasMesin = kapasitasMesin;
    }

    //Getter
    public int getKapasitasMesin(){
        return kapasitasMesin;
    }

    //Function
    public double hitungTotalMotor(int lamaSewa, int helmTambahan){
        double total = hitungBiayaDasar(lamaSewa) - hitungDiskon(lamaSewa);

        if(helmTambahan == 0 || helmTambahan == 1){
            return total + (helmTambahan * 10000);
        }else{
            return total;
        }
    }

    @Override 
    public void tampilkanStatusKendaraan(){
        System.out.println("Jenis Kendaraan: Motor");
        super.tampilkanStatusKendaraan();
    }
}
