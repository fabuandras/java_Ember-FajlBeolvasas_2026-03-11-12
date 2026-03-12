import java.text.Collator;
import java.util.Comparator;
import java.util.Locale;

public class EmberCimRendezo implements Comparator<Ember> {

    private Collator collator;

    public EmberCimRendezo() {
        collator = Collator.getInstance(new Locale("hu", "HU"));
    }

    @Override
    public int compare(Ember egyik, Ember masik) {
        return collator.compare(
                egyik.getCim(),
                masik.getCim()
        );
    }
}