package BackTraking;

public class printPermutation {
    static void printPermutations(String str, String perm, int idx) {
        if (idx == str.length()) {
            System.out.println(perm);
            return;
        }

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            String newStr = str.substring(0, i) + str.substring(i + 1);

            printPermutations(newStr, perm + ch, idx + 1);
        }
    }

    public static void main(String[] args) {
        String str = "abc";
        printPermutations(str, "", 0);
    }
}
