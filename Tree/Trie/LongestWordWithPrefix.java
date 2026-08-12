package Tree.Trie;

public class LongestWordWithPrefix {

    public static class Node{
        Node[] children;
        boolean eow;

        Node(){
            children = new Node[26];
            for(int i=0;i<26;i++){
                children[i] = null;
            }
            eow = false;
        }
    }

    static Node root = new Node();

    static void insert(String word){
        Node curr = root;
        for(int i=0;i<word.length();i++){
            int idx = word.charAt(i) - 'a';

            if(curr.children[idx]==null){
                curr.children[idx] = new Node();
            }
            if(i==word.length()-1){
                curr.children[idx].eow = true;
            }

            curr = curr.children[idx];
        }
    }

    static String ans = "";

    static void LongestWord(Node root, StringBuilder temp){
        if(root == null) return;

        for(int i=0;i<26;i++){
            if(root.children[i] != null && root.children[i].eow == true){
                temp.append((char)(i+'a'));
                if(temp.length() > ans.length()){
                    ans = temp.toString();
                }

                LongestWord(root.children[i], temp);
                temp.deleteCharAt(temp.length()-1);
            }
        }

    }

    public static void main(String[] args) {
        String[] words = {"a", "banana", "app", "ap", "appl", "apple"};

        for(int i=0;i<words.length;i++){
            insert(words[i]);
        }

        LongestWord(root, new StringBuilder(""));
        System.out.println(ans);

    }
    
}
