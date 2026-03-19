import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Tarolo<T> {
    private List<T> tarolo = new ArrayList<>();

    public void hozzaad(T elem) {
        tarolo.add(elem);
    }

    public List<T> getTarolo() {
        return tarolo;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (T elem : tarolo) {
            sb.append(elem.toString()).append("\n");
        }
        return sb.toString();
    }
}

class TermekTarolo extends Tarolo<Termek> {
    public void rendezArSzerint() {
        getTarolo().sort(Comparator.comparingInt(Termek::getAr));
    }
    public double keresesLegolcsobbDarabszam(int darabszam) {
        rendezArSzerint();

        int osszesAr = 0;
        int szamlalo = 0;

        for (Termek termek : getTarolo()) {
            if (szamlalo >= darabszam) {
                break;
            }
            osszesAr += termek.getAr();
            szamlalo++;
        }

        return szamlalo > 0 ? (double) osszesAr / szamlalo : 0.0;
    }
}

class FelszerelesTarolo extends Tarolo<Felszereles> {
    public void rendezBiztonsagiSzintSzerint() {
        getTarolo().sort(Comparator.comparingInt(Felszereles::getBiztonsagiSzint));
    }

    public long keresesBiztonsagiSzintAlapjan(int minBiztonsagiSzint) {
        int osszdarabszam = 0;

        for (Felszereles felszereles : getTarolo()) {
            if (felszereles.getBiztonsagiSzint() >= minBiztonsagiSzint) {
                osszdarabszam += felszereles.getDarabszam();
            }
        }
        return osszdarabszam;
    }
}
