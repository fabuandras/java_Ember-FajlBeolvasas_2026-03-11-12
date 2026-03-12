import java.util.ArrayList;
import java.util.Collections;
import java.text.Collator;
import java.util.Locale;

public class EmberLista {

    private ArrayList<Ember> emberek = new ArrayList<>();

    public void add(Ember e) {
        emberek.add(e);
    }

    public void kiir() {
        for (int i = 0; i < emberek.size(); i++) {
            System.out.println(emberek.get(i));
        }
    }

    public void rendezCimSzerint() {
        Collections.sort(emberek, new EmberCimRendezo());
    }

    public void rendezNevSzerint() {
        Collections.sort(emberek, new EmberNevRendezo());
    }

    public void rendezKorSzerint() {
        Collections.sort(emberek, new EmberKorRendezo());
    }

    public void kever() {
        Collections.shuffle(emberek);
    }

    public ArrayList<Ember> getEmberek() {
        return emberek;
    }

    // 1. feladat
    public String legidosebbNeve() {

        int maxIndex = 0;

        for (int i = 1; i < emberek.size(); i++) {
            if (emberek.get(i).getKor() > emberek.get(maxIndex).getKor()) {
                maxIndex = i;
            }
        }

        return emberek.get(maxIndex).getNev();
    }

    // 2. feladat
    public boolean mindenkiElm18() {

        int i = 0;
        boolean mindenkiElm18 = true;

        while (i < emberek.size() && mindenkiElm18) {
            if (emberek.get(i).getKor() < 18) {
                mindenkiElm18 = false;
            }
            i++;
        }

        return mindenkiElm18;
    }

    // 3. feladat
    public ArrayList<String> kulonbozoLakhelyek() {

        ArrayList<String> lakhelyek = new ArrayList<>();
        Collator collator = Collator.getInstance(new Locale("hu", "HU"));

        for (int j = 0; j < emberek.size(); j++) {

            String lakhely = emberek.get(j).getCim();
            boolean vanMar = false;

            int k = 0;
            while (k < lakhelyek.size() && !vanMar) {

                if (collator.compare(lakhelyek.get(k), lakhely) == 0) {
                    vanMar = true;
                }

                k++;
            }

            if (!vanMar) {
                lakhelyek.add(lakhely);
            }
        }

        return lakhelyek;
    }

    // 4. feladat
    public int holMennyienLaknak(String hely) {

        int db = 0;
        Collator collator = Collator.getInstance(new Locale("hu", "HU"));

        for (int i = 0; i < emberek.size(); i++) {
            if (collator.compare(emberek.get(i).getCim(), hely) == 0) {
                db++;
            }
        }

        return db;
    }
}