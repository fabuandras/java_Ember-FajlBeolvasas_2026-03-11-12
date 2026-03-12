import java.util.ArrayList;

public class EgyezoAdatok {

    public static void keres(ArrayList<Ember> emberek) {

        boolean talalt = false;

        for (int i = 0; i < emberek.size(); i++) {

            for (int j = i + 1; j < emberek.size(); j++) {

                Ember egyik = emberek.get(i);
                Ember masik = emberek.get(j);

                if (egyik.getNev().equals(masik.getNev()) && egyik.getKor() == masik.getKor() && egyik.getCim().equals(masik.getCim())) {

                    System.out.println("Név: " + egyik.getNev() + ",");
                    System.out.println("Kor: " + egyik.getKor() + " éves,");
                    System.out.println("Lakhely: " + egyik.getCim());
                    System.out.println();

                    talalt = true;
                }
            }
        }
        if (!talalt) {
            System.out.println("Nincs teljesen egyező adat.");
        }
    }
}