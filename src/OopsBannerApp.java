/**
 * OOPS Banner App - UC7
 * Demonstrates storing character patterns in a class
 */
public class OopsBannerApp {

    /**
     * Inner Static Class to store character and pattern
     */
    static class CharacterPatternMap {

        private char character;
        private String[] pattern;

        /**
         * Constructor
         * @param character banner character
         * @param pattern pattern lines
         */
        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        /**
         * Getter for character
         * @return character
         */
        public char getCharacter() {
            return character;
        }

        /**
         * Getter for pattern
         * @return pattern lines
         */
        public String[] getPattern() {
            return pattern;
        }
    }

    // Utility method for O pattern
    public static String[] getOPattern() {
        return new String[]{
                " ******** ",
                "*        *",
                "*        *",
                "*        *",
                "*        *",
                "*        *",
                " ******** "
        };
    }

    // Utility method for P pattern
    public static String[] getPPattern() {
        return new String[]{
                "******** ",
                "*       *",
                "*       *",
                "******** ",
                "*        ",
                "*        ",
                "*        "
        };
    }

    // Utility method for S pattern
    public static String[] getSPattern() {
        return new String[]{
                " ********",
                "*        ",
                "*        ",
                " ********",
                "        *",
                "        *",
                " ********"
        };
    }

    /**
     * Main Method
     */
    public static void main(String[] args) {

        CharacterPatternMap[] patterns = {
                new CharacterPatternMap('O', getOPattern()),
                new CharacterPatternMap('P', getPPattern()),
                new CharacterPatternMap('S', getSPattern())
        };

        String word = "OOPS";

        for (int i = 0; i < 7; i++) {

            StringBuilder line = new StringBuilder();

            for (char ch : word.toCharArray()) {

                for (CharacterPatternMap map : patterns) {

                    if (map.getCharacter() == ch) {
                        line.append(map.getPattern()[i]).append("  ");
                    }
                }
            }

            System.out.println(line);
        }
    }
}