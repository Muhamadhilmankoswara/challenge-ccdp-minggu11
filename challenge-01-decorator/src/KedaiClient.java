public class KedaiClient {
    public static void main(String[] args) {
        Minuman kopi = new KopiHitam();
        Minuman kopiSusu = new Susu(kopi);
        Minuman kopiSusuGulaAren = new GulaAren(kopiSusu);

        System.out.println(kopi.getDeskripsi() + " = Rp" + kopi.getHarga());
        System.out.println(kopiSusu.getDeskripsi() + " = Rp" + kopiSusu.getHarga());
        System.out.println(kopiSusuGulaAren.getDeskripsi() + " = Rp" + kopiSusuGulaAren.getHarga());
    }
}
