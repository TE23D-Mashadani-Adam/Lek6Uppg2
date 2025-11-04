import java.util.Arrays;

public class Larare {
    private String namn;
    private String[] ämnen;

    public Larare(String namn, String[] ämnen) {
        this.namn = namn;
        this.ämnen = ämnen;
    }

    public void set_ämnen(String[] ämnen){
        this.ämnen = ämnen;
    }

    public String[] get_ämnen(){
        return ämnen;
    }

   

}
