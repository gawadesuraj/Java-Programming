package DSA.SlidingWindow.LongestRepeatingCharacterReplacement;

public class Main {
    public static void main(String[] args) {

        String s = "AABAAC";
        int k = 2;
        characterReplacementFast(s, k);
        
    }
    public static int characterReplacementFast(String s, int k) {
    int[] freq = new int[26];
    int i = 0, maxLen = 0, maxFreq = 0;

    for (int j = 0; j < s.length(); j++) {
        int rightIdx = s.charAt(j) - 'A';
        freq[rightIdx]++;
        maxFreq = Math.max(maxFreq, freq[rightIdx]);

        while ((j - i + 1) - maxFreq > k) {
            freq[s.charAt(i) - 'A']--;
            i++;
        }

        maxLen = Math.max(maxLen, j - i + 1);
    }

    return maxLen;
}

    
}

