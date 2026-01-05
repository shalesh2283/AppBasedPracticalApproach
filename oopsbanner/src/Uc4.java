import java.util.*;

public class Uc4 {
    static class CharacterPatternMap {

        Character character;

        String[] charPattern;

        CharacterPatternMap(Character c, String[] cp) {
            this.character = c;
            this.charPattern = cp;
        }

        public static CharacterPatternMap[] createCharacterPattern() {

            return new CharacterPatternMap[] {
                    new CharacterPatternMap('O',
                            new String[] { "  *  ",
                                    " * * ",
                                    "*   *",
                                    "*   *",
                                    "*   *",
                                    " * * ",
                                    "  *  " }),

                    new CharacterPatternMap('P', new String[] {
                            "** ",
                            "*   *",
                            "*   *",
                            "** ",
                            "**     ",
                            "**     ",
                            "**     "
                    }),

                    new CharacterPatternMap('S', new String[] {
                            " *** ",
                            "**     ",
                            "**     ",
                            " *** ",
                            "     **",
                            "     **",
                            " *** "
                    }) };
        }

        public static String[] getCharacterPattern(Character ch, CharacterPatternMap[] charMap){

            for(CharacterPatternMap  c1 : charMap){
                if(c1.character == ch){
                    return c1.charPattern;
                }
            }
            return new String[]{};
        }

        public static void printMessage(String message, CharacterPatternMap[] charMap){

            ArrayList<String[]> l1 = new ArrayList<>();

            for(int i = 0; i < message.length(); i++){
                l1.add(getCharacterPattern(message.charAt(i), charMap));
            }

            for(int i = 0; i < 7; i++){
                StringBuilder s1 = new StringBuilder();
                for(int j = 0; j < l1.size(); j++){
                    s1.append(l1.get(j)[i] + " ");
                }
                System.out.println(s1);
            }

        }
    }

    public static void main(String[] args) {

        CharacterPatternMap[] charMap = CharacterPatternMap.createCharacterPattern();

        CharacterPatternMap.printMessage("OOPS", charMap);

    }
}