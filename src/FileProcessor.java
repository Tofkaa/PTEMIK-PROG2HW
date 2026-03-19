import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

// Fájlbeolvasás és feldolgozás
public class FileProcessor {
    private final TermekTarolo termekTarolo;
    private final FelszerelesTarolo felszerelesTarolo;

    public FileProcessor(TermekTarolo termekTarolo, FelszerelesTarolo felszerelesTarolo) {
        this.termekTarolo = termekTarolo;
        this.felszerelesTarolo = felszerelesTarolo;
    }

    public void feldolgozCSV(String fileName) {
        System.out.println("CSV feldolgozása...");
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String sor;
            while ((sor = br.readLine()) != null) {
                String[] adatok = sor.split(",");

                if (adatok.length == 4) {
                    String tipus = adatok[0].trim();
                    try {
                        if ("ceruza".equalsIgnoreCase(tipus)) {
                            int ar = Integer.parseInt(adatok[1].trim());
                            int darabszam = Integer.parseInt(adatok[2].trim());
                            String szin = adatok[3].trim();
                            termekTarolo.hozzaad(new Ceruza(ar, darabszam, szin));
                        } else if ("jegyzetfuzet".equalsIgnoreCase(tipus)) {
                            int ar = Integer.parseInt(adatok[1].trim());
                            int darabszam = Integer.parseInt(adatok[2].trim());
                            int lapszam = Integer.parseInt(adatok[3].trim());
                            termekTarolo.hozzaad(new Jegyzetfuzet(ar, darabszam, lapszam));
                        } else if ("maszk".equalsIgnoreCase(tipus)) {
                            int biztonsagiSzint = Integer.parseInt(adatok[1].trim());
                            int darabszam = Integer.parseInt(adatok[2].trim());
                            String rogzitesTipusa = adatok[3].trim();
                            felszerelesTarolo.hozzaad(new Maszk(biztonsagiSzint, darabszam, rogzitesTipusa));
                        } else if ("kesztyu".equalsIgnoreCase(tipus)) {
                            int biztonsagiSzint = Integer.parseInt(adatok[1].trim());
                            int darabszam = Integer.parseInt(adatok[2].trim());
                            String meret = adatok[3].trim();
                            felszerelesTarolo.hozzaad(new Kesztyu(biztonsagiSzint, darabszam, meret));
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Hiba az adatkonverziónál a sorban: " + sor);
                    }
                } else {
                    System.out.println("Hibás adatstruktúra a sorban: " + sor);
                }
            }
        } catch (IOException e) {
            System.out.println("Nem sikerült beolvasni a fájlt: " + e.getMessage());
        }
    }
}



