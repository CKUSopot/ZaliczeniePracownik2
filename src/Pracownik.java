import java.util.HashMap;

class Pracownik {
    private String nazwisko;
    private String stanowisko;
    private Double etat;
    private Double staz;
    public static final int LICZBA_GODZIN = 166;

    public String getNazwisko() {
        return nazwisko;
    }

    public void setNazwisko(String nazwisko) {
/*        if(nazwisko.length() <= 30)
            this.nazwisko = nazwisko;
        else
            this.nazwisko = nazwisko.substring(0,30);*/
        if (nazwisko.length() > 30) this.nazwisko = nazwisko.substring(0, 30);
        this.nazwisko = nazwisko;
    }

    public String getStanowisko() {
        return stanowisko;
    }

    public void setStanowisko(String stanowisko) {
        if (!stanowisko.equalsIgnoreCase("Programista") &&
                !stanowisko.equalsIgnoreCase("Analityk") &&
                !stanowisko.equalsIgnoreCase("Archytekt")) this.stanowisko = "Programista";
        this.stanowisko = stanowisko;
    }

    public Double getEtat() {
        return etat;
    }

    public void setEtat(Double etat) {
        if (etat < 0.0) this.etat = 0.0;
        if (etat > 2.0) this.etat = 2.0;
        this.etat = etat;
    }

    public Double getStaz() {
        return staz;
    }

    public void setStaz(Double staz) {
        if (staz < 0.0) this.staz = 0.0;
        if (staz > 50.0) this.staz = 50.0;
        this.staz = staz;
    }

    public Pracownik(String nazwisko, String stanowisko) {
        this.nazwisko = nazwisko;
        this.stanowisko = stanowisko;
        this.etat = 0.0;
        this.staz = 0.0;
    }

    public Pracownik(String nazwisko, String stanowisko, Double etat, Double staz) {
        this.setNazwisko(nazwisko);
        this.setStanowisko(stanowisko);
        this.setEtat(etat);
        this.setStaz(staz);
    }

    public Double getStawkaGodz(String stanowisko) {
        HashMap<String, Double> stawki = new HashMap<>();
        stawki.put("Programista", 85.0);
        stawki.put("Analityk", 100.0);
        stawki.put("Architekt", 120.0);
        return stawki.get(stanowisko);
    }

    public Double obliczPodstawe() {
        return getStawkaGodz(stanowisko) * this.etat * LICZBA_GODZIN;
    }

    public Double obliczDodatek() {
        return this.staz * 0.01 * obliczPodstawe();
    }

    public Double obliczWynagrodzenie() {
        return obliczPodstawe() + obliczDodatek();
    }

    @Override
    public String toString() {
        Double podstawa = obliczPodstawe();
        Double dodatek = obliczDodatek();
        Double wynagrodzenie = obliczWynagrodzenie();
        return String.format("%s; %s; %.2f; %.2f; %.2f; %.2f; %.2f", nazwisko, stanowisko, etat, staz, podstawa, dodatek, wynagrodzenie);
    }

}
