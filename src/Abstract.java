abstract class Termek {
    protected int ar;
    protected int darabszam;

    public Termek(int ar, int darabszam) {
        this.ar = ar;
        this.darabszam = darabszam;
    }

    public int getAr() {
        return ar;
    }

    public int getDarabszam() {
        return darabszam;
    }

    public String toString() {
        return "Ár: " + getAr() + ", Darabszám: " + getDarabszam();
    }
}

abstract class Felszereles {
    protected int biztonsagiSzint;
    protected int darabszam;

    public Felszereles(int biztonsagiSzint, int darabszam) {
        this.biztonsagiSzint = biztonsagiSzint;
        this.darabszam = darabszam;
    }

    public int getBiztonsagiSzint() {
        return biztonsagiSzint;
    }

    public int getDarabszam() {
        return darabszam;
    }

    public String toString() {
        return "Biztonsági szint: " + getBiztonsagiSzint() + ", Darabszám: " + getDarabszam();
    }
}
