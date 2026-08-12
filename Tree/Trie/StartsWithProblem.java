package Tree.Trie;

public class StartsWithProblem {

    static class Node{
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
        for(int i=0 ;i<word.length();i++){
            int idx = word.charAt(i) - 'a';
            if(curr.children[idx] == null){
                curr.children[idx] = new Node();
            }
            if(i == word.length()-1){
                curr.children[idx].eow = true;
            }

            curr = curr.children[idx];
        }
    }

    static boolean Prefix(String key){
        Node curr = root;
        for(int i=0;i<key.length();i++){
            int idx = key.charAt(i) - 'a';
            if(curr.children[idx] == null) return false;

            curr = curr.children[idx];
        }
        return true;
    }

    public static void main(String[] args) {
        String[] words = {"i", "like", "sam", "samsung", "mobile"};
        String key = "samsu";

        for(int i=0;i<words.length;i++){
            insert(words[i]);
        }
        System.out.println(Prefix(key));
    }
    
}
