public class SkolKlass {
    private String klassNamn;
    private Larare larare;
    private Elev[] elever;

    public SkolKlass(String klassNamn, Larare larare, Elev[] elever) {
        this.klassNamn = klassNamn;
        this.larare = larare;
        this.elever = elever;   
    }

    public void set_elever(Elev[] elever){
        this.elever = elever;
    }
    public Elev[] get_elever(){
        return elever;
    }
    public void set_larare(Larare larare){
        this.larare = larare;
    }
    public Larare get_larare(){
        return larare;
    }

}

