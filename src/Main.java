import model.Auto;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Student je klasa Student (predložak) za stavaranje objekta.Nkaon toga ime objekta
        Student student1 = new Student("Mate", 255);
        Student student2 = new Student("Pavle", 24);
        student1.prikazPodataka();
        System.out.println(student2.getIme());
        student2.setIme("Mate");
        //Print imena nakon setiranja imena
        System.out.println(student2.getIme());
        //Unos ocjene
        student1.setOcjena(2.2);
        //Printanje unešene ocjene studenta1
        System.out.println(student1.getOcjena());
        //objekt1 je tipa objekt (superklasa Objekt)
        Object objekt1 = new Student("PetarObjekt", 222);
        if (student1 instanceof Object) {
            System.out.println("Je.Student1 je instanca klase Objekt!!!");
            Object obj = (Object) student1; //casting pretvaranje iz jedne klase u drugu
        } else {
            System.out.println("Nije dio klase Objekt!!");
        }

        Auto auto1 = new Auto("Audi", "Crvena boja");
        Auto auto2 = new Auto("Renault", "Crna boja");
        auto1.prikazPodatakaAuto();
        auto2.prikazPodatakaAuto();
        auto1.setBoja("Druga boja");
        System.out.println(auto1.getBoja());
    }
}