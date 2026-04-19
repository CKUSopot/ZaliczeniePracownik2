import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;

public class ZaliczeniePracownik2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
//        String stanowisko = wczytajStanowisko("Podaj stanowisko (Programista, Analityk, Architekt): ");
//        String stanowisko = wczytajStanowiskoLista("Podaj stanowisko (Programista, Analityk, Architekt): ");
//        Double etat = wczytajMaxDouble("Podaj wielkość etatu: ", 2.0);
//        Pracownik pracownik = new Pracownik("Kowalski", "Programista", 1.5, 20.0);
//        System.out.printf(pracownik.toString());
        HashSet<String> nazwiska = new HashSet<>();
        try (BufferedReader br = new BufferedReader(new FileReader("nazwiska.txt"))){
            String linia;
            while ((linia = br.readLine()) != null){
                nazwiska.add(linia);
            }
        }catch (IOException e){
            System.err.println("Błąd odczytu pliku " + e.getMessage());
        }
        ArrayList<Pracownik> pracownicy = new ArrayList<>();
        for (String nazwisko: nazwiska){
            String stanowisko = wczytajStanowisko("Podaj stanowisko (Programista, Analityk, Architekt) dla " + nazwisko + ": ");
            Double etat = wczytajMaxDouble("Podaj wielkość etatu dla " + nazwisko + ": ", 2.0);
            Double staz = wczytajMaxDouble("Podaj wielkość stażu dla " + nazwisko + ": ", 50.0);
            Pracownik pracownik = new Pracownik(nazwisko, stanowisko, etat, staz);
            pracownicy.add(pracownik);
        }
        Collections.sort(pracownicy, Comparator.comparing(Pracownik::getNazwisko));
        try(PrintWriter pw = new PrintWriter("pracownicy.txt")){
            for(Pracownik pracownik: pracownicy) {
                pw.println(pracownik.toString());
            }
        }catch (IOException e) {
            System.err.println("Błąd zapisu do pliku " + e.getMessage());
        }
    }

    private static Double wczytajMaxDouble(String zacheta, double maks) {
        Double liczba;
        do {
            liczba = wczytajLiczbeDouble(zacheta);
            if (liczba > maks)
                System.out.printf("Wczytana liczba %.2f nie może być większa od %.2f\n", liczba, maks);
        } while (liczba > maks);
        return liczba;
    }

    private static Double wczytajLiczbeDouble(String zacheta) {
        Scanner scanner = new Scanner(System.in);
        boolean zlaLiczba; //true wskazuje, że wprowadzona niepoprawna liczbę
        Double liczba = 0d;
        //Odpytuj użytkownika o liczbę, gdy pojawia się wyjątek
        do {
            System.out.printf("%s", zacheta); //Wypisujemy zachętę
            try {
                zlaLiczba = false; //zakładamy, że wprowadzono poprawną liczbę
                liczba = scanner.nextDouble(); //wczytujemy liczbę
            } catch (InputMismatchException e) { //jeśli liczba ma niepoprawny format pojawi się wyjątek
                System.out.println("Wprowadzono nieprawidłową liczbę."); //informujemy o nieprawidłowo wprowadzonej liczbie
                scanner.nextLine(); //konieczne wyczyszczenie bufora klawiatury
                zlaLiczba = true; ////wprowadzono niepoprawną liczbę - pętla się powtórzy
            }
        } while (zlaLiczba); //pętlę wykonuje
        return liczba; //więc można ją zwrócić
    }

    private static String wczytajStanowiskoLista(String zacheta) {
        Set<String> dopuszczalne = Set.of("programista", "analityk", "architekt", "hydraulik");
        String stanowisko;
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.printf("%s", zacheta);
            stanowisko = scanner.nextLine().toLowerCase(Locale.ROOT);
            if (!dopuszczalne.contains(stanowisko))
                System.out.printf("Wpisz jedno ze stanowisk %s\n", dopuszczalne.toString());
        } while (!dopuszczalne.contains(stanowisko));
        return stanowisko;
    }

    private static String wczytajStanowisko(String s) {
        Scanner scanner = new Scanner(System.in);
        boolean poprawnaNazwa = true;
        String stanowisko;
        do {
            poprawnaNazwa = true;
            System.out.printf("%s", s);
            stanowisko = scanner.nextLine();
            if (!stanowisko.equalsIgnoreCase("Programista") &&
                    !stanowisko.equalsIgnoreCase("Analityk") &&
                    !stanowisko.equalsIgnoreCase("Architekt")) {
                System.out.printf("Wpisz jedno ze stanowisk: Programista, Analityk, Architekt\n");
                poprawnaNazwa = false;
            }
        } while (!poprawnaNazwa);
        return stanowisko;
    }
}