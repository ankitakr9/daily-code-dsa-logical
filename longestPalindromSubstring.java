public class longestPalindromSubstring {
    

    public String longestPalindrome(String s) {

        String longest = "";

        for (int i = 0; i <= s.length() - 1; i++) {

            for (int j = i; j <= s.length(); j++) {

                String sub = s.substring(i, j);

                if (isPallindrome(sub)) {

                    if (sub.length() > longest.length()) {
                        longest = sub;
                    }
                }
            }
        }

        return longest;
    }

    private static boolean isPallindrome(String s) {

        int i = 0, j = s.length() - 1;

        while (i < j) {

            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }

            i++;
            j--;
        }

        return true;
    }

    public static void main(String[] args) {

        longestPalindromSubstring obj = new longestPalindromSubstring();

        // Example 1
        String s1 = "babad";
        System.out.println("Longest Palindrome: " + obj.longestPalindrome(s1));

        // Example 2
        String s2 = "cbbd";
        System.out.println("Longest Palindrome: " + obj.longestPalindrome(s2));
    }
}

