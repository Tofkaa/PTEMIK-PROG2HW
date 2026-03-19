class Ceruza extends Termek {
    private String szin;

    public Ceruza(int ar, int darabszam, String szin) {
        super(ar, darabszam);
        this.szin = szin;
    }

    public String toString() {
        return "Ceruza: " + super.toString() + ", Szín: " + szin;
    }
}


class Jegyzetfuzet extends Termek {
    private int lapszam;

    public Jegyzetfuzet(int ar, int darabszam, int lapszam) {
        super(ar, darabszam);
        this.lapszam = lapszam;
    }

    public String toString() {
        return "Jegyzetfüzet: " + super.toString() + ", Lapszám: " + lapszam;
    }
}


class Maszk extends Felszereles {
    private String rogzitesTipusa;

    public Maszk(int biztonsagiSzint, int darabszam, String rogzitesTipusa) {
        super(biztonsagiSzint, darabszam);
        this.rogzitesTipusa = rogzitesTipusa;
    }

    public String toString() {
        return "Maszk: " + super.toString() + ", Rögzítés típusa: " + rogzitesTipusa;
    }
}


class Kesztyu extends Felszereles {
    private String meret;

    public Kesztyu(int biztonsagiSzint, int darabszam, String meret) {
        super(biztonsagiSzint, darabszam);
        this.meret = meret;
    }

    public String toString() {
        return "Kesztyű: " + super.toString() + ", Méret: " + meret;
    }
}
