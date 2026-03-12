import java.util.Comparator;

public class EmberKorRendezo implements Comparator<Ember> {

    @Override
    public int compare(Ember egyik, Ember masik) {

        if (egyik.getKor() > masik.getKor()) return 1;
        if (egyik.getKor() < masik.getKor()) return -1;

        return 0;
    }
}