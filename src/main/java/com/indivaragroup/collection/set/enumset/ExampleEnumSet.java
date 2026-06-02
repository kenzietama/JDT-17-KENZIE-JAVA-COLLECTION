package com.indivaragroup.collection.set.enumset;


import java.util.EnumSet;

public class ExampleEnumSet {
    public static void main(String[] args) {
        EnumSet<Hari> hariKerja = EnumSet.of(Hari.SENIN, Hari.SELASA, Hari.RABU, Hari.KAMIS, Hari.JUMAT);

        EnumSet<Hari> akhirPekan = EnumSet.of(Hari.SABTU, Hari.MINGGU);

        EnumSet<Hari> semuaHari = EnumSet.allOf(Hari.class);

        System.out.println("harikerja : " + hariKerja);
        System.out.println("akhirpekan : " + akhirPekan);
        System.out.println("semuahari : " + semuaHari);
    }
}
