public class BioskopRumah {
    private final Proyektor proyektor;
    private final Speaker speaker;
    private final Lampu lampu;

    public BioskopRumah() {
        this.proyektor = new Proyektor();
        this.speaker = new Speaker();
        this.lampu = new Lampu();
    }

    public void mulaiNonton() {
        System.out.println("Memulai pengalaman menonton:");
        proyektor.nyalakan();
        speaker.nyalakan();
        speaker.aturVolume(5);
        lampu.redupkan();
    }

    public void selesaiNonton() {
        System.out.println("Mengakhiri pengalaman menonton:");
        lampu.terangkan();
        speaker.matikan();
        proyektor.matikan();
    }
}
