import java.util.HashMap;
import java.util.Map;

public class OopsBannerApp {

    /**
     * Utility method to build the character pattern map
     * @return Map containing character patterns
     */
    public static Map<Character, String[]> getCharacterPatterns() {

        Map<Character, String[]> patternMap = new HashMap<>();

        patternMap.put('O', new String[]{
                " ******** ",
                "        *",
                "*        *",
                "*        *",
                "*        *",
                "*        *",
                " ******** "
        });

        patternMap.put('P', new String[]{
                "******** ",
                "*       *",
                "*       *",
                "******** ",
                "*        ",
                "*        ",
                "*        "
        });

        patternMap.put('S', new String[]{
                " ********",
                "*        ",
                "*        ",
                " ********",
                "        *",
                "        *",
                " ********"
        });

        return patternMap;
    }

    /**
     * Function to display banner text
     * @param text word to display
     * @param patternMap map containing character patterns
     */
    public static void printBanner(String text, Map<Character, String[]> patternMap) {

        for (int i = 0; i < 7; i++) {

            StringBuilder line = new StringBuilder();

            for (char ch : text.toCharArray()) {

                String[] pattern = patternMap.get(ch);

                if (pattern != null) {
                    line.append(pattern[i]).append("  ");
                }
            }

            System.out.println(line);
        }
    }

    /**
     * Main Method
     */
    public static void main(String[] args) {

        Map<Character, String[]> patternMap = getCharacterPatterns();

        String word = "OOPS";

        printBanner(word, patternMap);
    }
}