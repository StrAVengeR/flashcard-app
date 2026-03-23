package organizer;

import model.FlashCard;
import java.util.*;

public class RandomSorter implements CardOrganizer {
    public List<FlashCard> organize(List<FlashCard> cards) {
        Collections.shuffle(cards);
        return cards;
    }
}