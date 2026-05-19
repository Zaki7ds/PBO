/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tugas2;

/**
 * Fitrah Azzaki 2501083008
 */
public class KaryawanKontrak extends Karyawan{
    private double honor;
    private int jam;

    public KaryawanKontrak(double honor, int jam, String nama, int id) {
        super(nama, id);
        this.honor = honor;
        this.jam = jam;
    }

    public double getHonor() {
        return honor;
    }

    public void setHonor(double honor) {
        this.honor = honor;
    }

    public int getJam() {
        return jam;
    }

    public void setJam(int jam) {
        this.jam = jam;
    }
    
    @Override
    public void prosesGaji(){
        System.out.println("Anda Karyawan Kontrak");
        System.out.println("Honor Anda: "+honor);
        double totalGaji=honor*jam;
        System.out.println("Total Gaji Anda: "+totalGaji);
    }
}
