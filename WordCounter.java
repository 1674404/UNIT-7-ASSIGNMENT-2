import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

public class WordCounter {
    private List<String> words;

    public WordCounter(String fileName) throws FileNotFoundException {
        words = new ArrayList<String>();

        Scanner input = new Scanner(new File(fileName), "UTF-8");

        while (input.hasNext()) {
            String word = input.next();

            word = word.replace(",", "");
            word = word.replace(".", "");
            word = word.replace("?", "");
            word = word.replace("!", "");

            word = word.toLowerCase(Locale.ROOT);

            if (!word.isEmpty()) {
                words.add(word);
            }
        }

        input.close();
    }

    public int getWordCount() {
        return words.size();
    }

    public void countWords(Map<String, Integer> counts) {
        for (String word : words) {
            if (counts.containsKey(word)) {
                counts.put(word, counts.get(word) + 1);
            } else {
                counts.put(word, 1);
            }
        }
    }

    public void printTopFive(Map<String, Integer> counts) {
        String[] selected = new String[5];

        
        for (int rank = 0; rank < selected.length; rank++) {
            String bestWord = null;
            int bestCount = 0;

            for (Map.Entry<String, Integer> entry : counts.entrySet()) {
                String word = entry.getKey();

                if (word.length() <= 6) {
                    continue;
                }

                boolean alreadySelected = false;

                for (int i = 0; i < rank; i++) {
                    if (word.equals(selected[i])) {
                        alreadySelected = true;
                        break;
                    }
                }

                if (!alreadySelected) {
                    int count = entry.getValue();

                    if (bestWord == null || count > bestCount
                            || (count == bestCount
                            && word.compareTo(bestWord) < 0)) {
                        bestWord = word;
                        bestCount = count;
                    }
                }
            }
            if (bestWord == null) {
                break;
            }

            selected[rank] = bestWord;
            System.out.println(bestWord + ": " + bestCount);
        }
    }
}