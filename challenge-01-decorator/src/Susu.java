public class Susu extends TambahanMinuman {
    public Susu(Minuman minuman) {
        super(minuman);
    }

    @Override
    public String getDeskripsi() {
        return super.getDeskripsi() + " + Susu";
    }

    @Override
    public int getHarga() {
        return super.getHarga() + 3000;
    }
}
