public class GulaAren extends TambahanMinuman {
    public GulaAren(Minuman minuman) {
        super(minuman);
    }

    @Override
    public String getDeskripsi() {
        return super.getDeskripsi() + " + Gula Aren";
    }

    @Override
    public int getHarga() {
        return super.getHarga() + 4000;
    }
}
