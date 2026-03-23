package util;

import model.FlashCard;
import java.io.*;
import java.util.*;

public class FileLoader {

    public static List<FlashCard> load(String filename) throws IOException {
        List<FlashCard> cards = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(filename));

        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split("::");
            if (parts.length == 2) {
                cards.add(new FlashCard(parts[0], parts[1]));
            }
        }

        br.close();
        return cards;
    }
}
