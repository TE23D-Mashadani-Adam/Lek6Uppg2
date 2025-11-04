public class Elev {
    private int pnr;
    private String namn;
    private String klass;

    public Elev(int pnr, String namn, String klass) {
        this.pnr = pnr;
        this.namn = namn;
        this.klass = klass;
    }

    public int get_pnr() {
        return pnr;
    }

    public String get_namn() {
        return namn;
    }

    public void set_namn(String namn) {
        this.namn = namn;
    }

    public void set_klass(String klass) {
        this.klass = klass;
    }

}
