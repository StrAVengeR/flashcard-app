package organizer;

import model.FlashCard;
import java.util.List;

public interface CardOrganizer {
    List<FlashCard> organize(List<FlashCard> cards);
}
