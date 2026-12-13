package wordplay;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import wordplay.io.DictionaryReader;
import wordplay.io.NamesReader;

public class NamesInDictionary {

    private static List<String> finnishNames = NamesReader.readFirstNames();
    private static List<String> finnishWords = DictionaryReader.readFinnishWords();

    public static void main(String[] args) {
        // HashSet tra cứu nhanh (trung bình O(1))
        Set<String> words = new HashSet<>();
        for (String word : finnishWords) {
            words.add(word.toLowerCase());
        }

        // Loại tên trùng (tên dùng cho cả nam và nữ), giữ nguyên thứ tự
        Set<String> uniqueNames = new LinkedHashSet<>(finnishNames);

        int count = 0;
        for (String name : uniqueNames) {
            // Từ trong từ điển viết thường, còn tên viết hoa chữ cái đầu
            if (words.contains(name.toLowerCase())) {
                System.out.println(name);
                count++;
            }
        }

        System.out.println("Found " + count + " names.");
    }
}