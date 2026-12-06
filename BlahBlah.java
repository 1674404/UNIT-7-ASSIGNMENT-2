import java.io.FileNotFoundException;
import java.util.TreeMap;

public class BlahBlah {
    public static void main(String[] args) {
        String fileName = "sample.txt";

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

        } catch (FileNotFoundException e) {
            System.out.println("Cannot find file: " + fileName);
        }
    }
}