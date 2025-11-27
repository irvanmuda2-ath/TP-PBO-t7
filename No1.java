package PraktikumPbo;

public class No1 {

    String nama;
    int umur;

    public No1(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    // Methodnya
    public void tampil() {
        System.out.println("Nama : " + nama);
        System.out.println("Umur : " + umur);
    }

    public static void main(String[] args) {

        No1 orang = new No1("Athaya", 19);

        orang.tampil();
    }
}