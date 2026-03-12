import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        EmberLista lista = new EmberLista();

        try {

            File fajl = new File("src/adatok");
            Scanner olvaso = new Scanner(fajl);

            olvaso.nextLine();

            while (olvaso.hasNextLine()) {

                String sor = olvaso.nextLine();
                String[] adatok = sor.split(";");

                String nev = adatok[0];
                int kor = Integer.parseInt(adatok[1]);
                String cim = adatok[2];

                lista.add(new Ember(nev, kor, cim));
            }

            olvaso.close();

        } catch (FileNotFoundException e) {
            System.out.println("Nem található a fájl.");
        }


        System.out.println("\n-----[ Név szerint rendezve ]-----");
        lista.rendezNevSzerint();
        lista.kiir();

        System.out.println("\n\n-----[ Kor szerint rendezve ]------");
        lista.rendezKorSzerint();
        lista.kiir();

        System.out.println("\n\n-----[ Cím szerint rendezve ]-----");
        lista.rendezCimSzerint();
        lista.kiir();


        System.out.println("\n\n-----[ Keverve ]-----");
        lista.kever();
        lista.kiir();


        System.out.println("\n\n-----[ Egyező adatok keresése ]-----");
        EgyezoAdatok.keres(lista.getEmberek());


        /* Feladatok:
            1. feladat: legidősebb neve – maximum kiválasztás tétele
            2. feladat: mindenki elmúlt 18? – eldöntés tétele
            3. feladat: hányféle helyen laknak? – megszámlálás tétel + eldöntés tétel
            4. feladat: Hol, mennyien laknak? – megszámlálás tétel
        */


        System.out.println("\n1. feladat:");
        System.out.println("\tLegidősebb neve: " + lista.legidosebbNeve());

        System.out.println("\n2. feladat:");
        System.out.println("\tMindenki elmúlt 18? - " + (lista.mindenkiElm18() ? "Igen" : "Nem"));

        System.out.println("\n3. feladat:");

        ArrayList<String> lakhelyek = lista.kulonbozoLakhelyek();
        System.out.println("\tKülönböző lakhelyek száma: " + lakhelyek.size());

        System.out.println("\n4. feladat: \n\tHol, mennyien laknak?");

        for (int i = 0; i < lakhelyek.size(); i++) {

            String hely = lakhelyek.get(i);
            int db = lista.holMennyienLaknak(hely);

            System.out.println("\t\t" + hely + ": " + db + " fő");
        }
    }
}