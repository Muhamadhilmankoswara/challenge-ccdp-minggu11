public abstract class TambahanMinuman implements Minuman {
    protected final Minuman minuman;

    public TambahanMinuman(Minuman minuman) {
        this.minuman = minuman;
    }

    @Override
    public String getDeskripsi() {
        return minuman.getDeskripsi();
    }

    @Override
    public int getHarga() {
        return minuman.getHarga();
    }
}
