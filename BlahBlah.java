import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.TreeMap;

public class BlahBlah {
    public static void main(String[] args) {
        String fileName = "Frankenstein.txt";

        try {
            WordCounter counter = new WordCounter(fileName);

            System.out.println("Words loaded: " + counter.getWordCount());

            System.out.println("TreeMap top five:");

            long start = System.nanoTime();

            TreeMap<String, Integer> treeCounts =
                    new TreeMap<String, Integer>();

            counter.countWords(treeCounts);
            counter.printTopFive(treeCounts);

            long end = System.nanoTime();

            double treeTime = (end - start) / 1000000.0;

            System.out.printf("TreeMap time: %.3f ms%n", treeTime);

            System.out.println("HashMap top five:");

            start = System.nanoTime();

            HashMap<String, Integer> hashCounts =
                    new HashMap<String, Integer>();

            counter.countWords(hashCounts);
            counter.printTopFive(hashCounts);

            end = System.nanoTime();

            double hashTime = (end - start) / 1000000.0;

            System.out.printf("HashMap time: %.3f ms%n", hashTime);

            System.out.println("All word counts match: "
                    + treeCounts.equals(hashCounts));

        } catch (FileNotFoundException e) {
            System.out.println("Cannot find file: " + fileName);
        }
    }
}
