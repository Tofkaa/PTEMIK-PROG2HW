import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final TermekTarolo termekTarolo = new TermekTarolo();
    private static final FelszerelesTarolo felszerelesTarolo = new FelszerelesTarolo();

    public static void main(String[] args) {
        adatBevitel();
        rendezesOpcio();
        keresesiOpcio();
    }

    private static void adatBevitel() {
        System.out.println("Válasszon adatbeviteli módot:");
        System.out.println("1. Adatok betöltése CSV fájlból");
        System.out.println("2. Adatok megadása kézzel");

        int adatBevitelMod = scanner.nextInt();
        scanner.nextLine();

        if (adatBevitelMod == 1) {
            csvAdatBevitel();
        } else if (adatBevitelMod == 2) {
            keziAdatBevitel();
        } else {
            System.out.println("Érvénytelen választás!");
        }
    }

    private static void csvAdatBevitel() {
        System.out.println("Adja meg a CSV fájl nevét:");
        String csvFajlNev = scanner.nextLine();

        FileProcessor fileProcessor = new FileProcessor(termekTarolo, felszerelesTarolo);
        fileProcessor.feldolgozCSV(csvFajlNev);  // Tesztelő sor: a kért fájl beolvasása a megadott fájlnév alapján
    }

    private static void keziAdatBevitel() {
        while (true) {
            System.out.println("\nMit szeretne hozzáadni?");
            System.out.println("1. Ceruza");
            System.out.println("2. Jegyzetfüzet");
            System.out.println("3. Maszk");
            System.out.println("4. Kesztyű");
            System.out.println("5. Kilépés");

            int valasztas = scanner.nextInt();
            scanner.nextLine();

            if (valasztas == 5) break;

            switch (valasztas) {
                case 1:
                    hozzaadCeruza(termekTarolo);
                    break;
                case 2:
                    hozzaadJegyzetfuzet(termekTarolo);
                    break;
                case 3:
                    hozzaadMaszk(felszerelesTarolo);
                    break;
                case 4:
                    hozzaadKesztyu(felszerelesTarolo);
                    break;
                default:
                    System.out.println("Érvénytelen választás.");
            }
        }
    }
    private static void hozzaadCeruza(TermekTarolo termekTarolo) {
            System.out.println("Adja meg a ceruza árát:");
            int ar = scanner.nextInt();
            System.out.println("Adja meg a ceruza darabszámát:");
            int darabszam = scanner.nextInt();
            scanner.nextLine();
            System.out.println("Adja meg a ceruza színét:");
            String szin = scanner.nextLine();

            termekTarolo.hozzaad(new Ceruza(ar, darabszam, szin));
        }
        private static void hozzaadJegyzetfuzet(TermekTarolo termekTarolo) {
            System.out.println("Adja meg a jegyzetfüzet árát:");
            int ar = scanner.nextInt();
            System.out.println("Adja meg a jegyzetfüzet darabszámát:");
            int darabszam = scanner.nextInt();
            System.out.println("Adja meg a jegyzetfüzet lapszámát:");
            int lapszam = scanner.nextInt();

            termekTarolo.hozzaad(new Jegyzetfuzet(ar, darabszam, lapszam));
        }

        private static void hozzaadMaszk(FelszerelesTarolo felszerelesTarolo) {
            System.out.println("Adja meg a maszk biztonsági szintjét:");
            int biztonsagiSzint = scanner.nextInt();
            System.out.println("Adja meg a maszk darabszámát:");
            int darabszam = scanner.nextInt();
            scanner.nextLine();
            System.out.println("Adja meg a maszk rögzítés típusát:");
            String rogzitesTipusa = scanner.nextLine();

            felszerelesTarolo.hozzaad(new Maszk(biztonsagiSzint, darabszam, rogzitesTipusa));
        }
        private static void hozzaadKesztyu(FelszerelesTarolo felszerelesTarolo) {
            System.out.println("Adja meg a kesztyű biztonsági szintjét:");
            int biztonsagiSzint = scanner.nextInt();
            System.out.println("Adja meg a kesztyű darabszámát:");
            int darabszam = scanner.nextInt();
            scanner.nextLine();
            System.out.println("Adja meg a kesztyű méretét:");
            String meret = scanner.nextLine();

            felszerelesTarolo.hozzaad(new Kesztyu(biztonsagiSzint, darabszam, meret));
        }
    private static void rendezesOpcio() {
        System.out.println("Kívánja rendezni a termékeket ár szerint, a felszereléseket pedig biztonsági szint szerint?");
        System.out.println("1 - termékek rendezése");
        System.out.println("2 - felszerelések rendezése");
        System.out.println("3 - mindkettő rendezése");
        System.out.println("4 - Ne rendezzen");

        int rendezesValasztas = scanner.nextInt();

        switch(rendezesValasztas){
            case 1:
                System.out.println("\nTermékek tárolója:");
                System.out.println(termekTarolo);
                termekTarolo.rendezArSzerint();
                System.out.println("Rendezett termékek ár szerint:");
                System.out.println(termekTarolo);
                break;
            case 2:
                System.out.println("\nFelszerelések tárolója:");
                System.out.println(felszerelesTarolo);
                felszerelesTarolo.rendezBiztonsagiSzintSzerint();
                System.out.println("Rendezett felszerelések biztonsági szint szerint:");
                System.out.println(felszerelesTarolo);
                break;
            case 3:
                System.out.println("\nTermékek tárolója:");
                System.out.println(termekTarolo);
                termekTarolo.rendezArSzerint();
                System.out.println("Rendezett termékek ár szerint:");
                System.out.println(termekTarolo);

                System.out.println("\nFelszerelések tárolója:");
                System.out.println(felszerelesTarolo);
                felszerelesTarolo.rendezBiztonsagiSzintSzerint();
                System.out.println("Rendezett felszerelések biztonsági szint szerint:");
                System.out.println(felszerelesTarolo);
                break;
            case 4:
                System.out.println("\nTermékek tárolója:");
                System.out.println(termekTarolo);

                System.out.println("\nFelszerelések tárolója:");
                System.out.println(felszerelesTarolo);
                break;
            default:
                System.out.println("Érvénytelen választás!");

        }
    }

    private static void keresesiOpcio() {
        System.out.println("\nKeresési lehetőségek:");
        System.out.println("1. Termékek keresése legolcsóbb darabszám alapján");
        System.out.println("2. Felszerelések biztonsági szint alapján");
        System.out.println("3. Kilépés");
        int keresesiValasztas = scanner.nextInt();

        switch (keresesiValasztas) {
            case 1:
                System.out.println("Adja meg, hogy az első hány legolcsóbb termék átlagárára kíváncsi:");
                int darabszam = scanner.nextInt();
                double atlagAr = termekTarolo.keresesLegolcsobbDarabszam(darabszam);
                System.out.println("A legolcsóbb termékek átlagára: " + atlagAr);
                break;
            case 2:
                System.out.println("Adja meg a keresett minimális biztonsági szintet:");
                int minBiztonsagiSzint = scanner.nextInt();
                long talalatokSzama = felszerelesTarolo.keresesBiztonsagiSzintAlapjan(minBiztonsagiSzint);
                System.out.println("A megfelelő felszerelések száma: " + talalatokSzama);
                break;
            case 3:
                System.out.println("Kilépés...");
                break;
            default:
                System.out.println("Érvénytelen választás.");
        }
    }
}
