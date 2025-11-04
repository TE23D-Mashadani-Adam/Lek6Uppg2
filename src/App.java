public class App {
    public static void main(String[] args) throws Exception {
        String[] ämnen = {"Matte", "Fysik", "Engelska"};
        String[] ämnen2 = {"Matte", "Idrott"};
        Larare larare = new Larare("Adam", ämnen);

        System.out.println(larare.get_ämnen());

        larare.set_ämnen(ämnen2);

        System.out.println(larare.get_ämnen());
    }
}
