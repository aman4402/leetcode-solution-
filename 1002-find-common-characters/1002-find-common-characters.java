
import java.util.*;

class Solution {
    public List<String> commonChars(String[] words) {

        List<String> result = new ArrayList<>();

        int[] common = new int[26];

       
        for (int i = 0; i < words[0].length(); i++) {
            char ch = words[0].charAt(i);
            common[ch - 'a']++;
        }

        for (int i = 1; i < words.length; i++) {

            int[] current = new int[26];


            for (int j = 0; j < words[i].length(); j++) {
                char ch = words[i].charAt(j);
                current[ch - 'a']++;
            }

          
            for (int j = 0; j < 26; j++) {
                common[j] = Math.min(common[j], current[j]);
            }
        }

       
        for (int i = 0; i < 26; i++) {

            while (common[i] > 0) {
                result.add(String.valueOf((char)(i + 'a')));
                common[i]--;
            }
        }

        return result;
    }
}