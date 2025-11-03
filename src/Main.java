public class Main {
    public static void main(String[] args) {
        Notatka notatka = new Notatka("Kartkowka", "tresc to nie wszystko");
        Notatka notatka1 = new Notatka("Ucze sie", "bo lubie");
        notatka.wyswietlTytulTresc();
        notatka.diagnostyczna();
        notatka1.wyswietlTytulTresc();
        notatka1.diagnostyczna();
    }
}