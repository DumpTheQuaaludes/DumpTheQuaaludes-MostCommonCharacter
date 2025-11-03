import java.util.Map;
import java.util.HashMap;

public class MostCommonCharacter {
    /**
     * Find the most common character in str.
     * You could use a HashMap that maps a Character key to an Int value to represent how many times a Character has
     * been spotted.
     * @param str A String.
     * @return the most common character within str.
     */
    public char recurringChar(String str)
    {
        Map<Character, Integer> character_counter = new HashMap<>();

        for(int i = 0; i < str.length(); i++)
        {
            if(character_counter.containsKey(str.charAt(i)))
            {
                character_counter.put(str.charAt(i), character_counter.get(str.charAt(i)) + 1);
            }
            
            else
            {
                character_counter.put(str.charAt(i), 1);
            }
        }

        int highest_count = Integer.MIN_VALUE;
        char highest_char = ' ';
        for(Map.Entry<Character, Integer> e : character_counter.entrySet())
        {
            if(e.getValue() > highest_count)
            {
                highest_char = e.getKey();
                highest_count = e.getValue();
            }
        }

        return highest_char;
    }
}
