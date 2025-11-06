package model;

public class Auto {
    private String ime;
    private String boja;

    public Auto(String ime, String boja) {
        this.ime = ime;
        this.boja = boja;
    }

    public String getIme() {
        return ime;
    }

    public String getBoja() {
        return boja;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public void setBoja(String boja) {
        this.boja = boja;
    }

    public void prikazPodatakaAuto() {
        System.out.println("Ime Auta:\t" + this.ime + ",\tBoja auta :\t" + this.boja);
    }
}
