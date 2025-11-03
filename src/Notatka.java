/**
 * klasa: Notatka
 * opis: klasa do tworzenia notatek
 * pola: liczbaNotatek - liczba calkowita przechowujaca ilosc notatek
 * unikalnyIdentyfikator - unikatowy nr notatki
 * tytulNotatki - zmienna tekstowa na tytul notatki
 * tresNotatki - zmienna tekstowa na tresc notatki
 * autor - 0000000000
 */
public class Notatka {
    private static int liczbaNotatek;
    private int unikalnyIdentyfikator;
    protected String tytulNotatki;
    protected String trescNotatki;

    public Notatka(String tytulNotatki, String trescNotatki) {
        this.tytulNotatki = tytulNotatki;
        this.trescNotatki = trescNotatki;
        liczbaNotatek++;
        unikalnyIdentyfikator = liczbaNotatek;
    }
    public void wyswietlTytulTresc(){
        System.out.println("tytul: "+ tytulNotatki+ " tresc: "+ trescNotatki);
    }
    public void diagnostyczna(){
        System.out.println(tytulNotatki +"; "+trescNotatki+"; "+liczbaNotatek+"; "+unikalnyIdentyfikator);
    }

}
