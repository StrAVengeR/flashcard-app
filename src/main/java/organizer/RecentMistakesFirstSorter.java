package organizer;

import model.FlashCard;
import java.util.*;

public class RecentMistakesFirstSorter implements CardOrganizer {

    public List<FlashCard> organize(List<FlashCard> cards) {
        List<FlashCard> wrong = new ArrayList<>();
        List<FlashCard> correct = new ArrayList<>();

        for (FlashCard c : cards) {
            if (c.getWrongCount() > 0) {
                wrong.add(c);
            } else {
                correct.add(c);
            }
        }

        wrong.addAll(correct);
        return wrong;
    }
}