public class Student {
    private String ime;
    private double ocjena;
    private final int studentID;

    //Konstruktor s ključnom riječju public
    public Student(String ime, int studentID) {
        //klučna riječ this varijabla ime je koja dođe od objekta pohrani u varijablu ime
        this.ime = ime;
        this.studentID = studentID;
        this.ocjena = 0.0; //Definiramo početnu (default) vrijednost
    }

    //Definicija gettera,definira se tip podatka koji se vraća
    public String getIme() {
        return ime;
    }

    public double getOcjena() {
        return ocjena;
    }

    //Student id je tipa integer zbog ključne riječi return
    public int getStudentID() {
        return studentID;
    }

    //Setter za ime ,neće biti za student ID jer je final
    public void setIme(String ime) {
        this.ime = ime;
    }

    public void setOcjena(double ocjena) {
//        this.ocjena = ocjena;
        //Umetnuti provjeru unesene ocjene,postaviti mogućnost ocjenu od 1.0 do 5.0
        //U slučaju drugo unosa ispisati poruku
        if (ocjena >= 1.0 && ocjena <= 5.0) {
            this.ocjena = ocjena;
            System.out.println("Uspješan unos ocjene za Ime studenta :" + this.ime);
        } else {
            System.out.println("Ocjena nije u zadanom intervali od 1.0 do 5.0");
        }
    }

    public void prikazPodataka() {
        System.out.println("Ime:" + ime + ",Id studenta" + studentID + ",Ocjena:" + ocjena);
    }

}
