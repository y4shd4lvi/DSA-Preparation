
import java.util.*;

class Trie {

    static class Node {
        Node child[] = new Node[26];
        boolean eow = false;
    }

    Node root = new Node();

    // Insertion
    public void insertion(String word) {

        Node curr = root;

        for (int i = 0; i < word.length(); i++) {

            int idx = word.charAt(i) - 'a';

            if (curr.child[idx] == null) {
                curr.child[idx] = new Node();
            }

            curr = curr.child[idx];
        }

        curr.eow = true;
    }

    // Search
    public boolean search(String word) {

        Node curr = root;

        for (int i = 0; i < word.length(); i++) {

            int idx = word.charAt(i) - 'a';

            if (curr.child[idx] == null) {
                return false;
            }

            curr = curr.child[idx];
        }

        return curr.eow;
    }


    public static void main(String[] args) {

        Trie trie = new Trie();

        // Insert words
        trie.insertion("apple");
        trie.insertion("app");
        trie.insertion("mango");
        trie.insertion("man");
        trie.insertion("bat");

        // Search words
        System.out.println(trie.search("apple"));  // true
        System.out.println(trie.search("app"));    // true
        System.out.println(trie.search("appl"));   // false
        System.out.println(trie.search("mango"));  // true
        System.out.println(trie.search("man"));    // true
        System.out.println(trie.search("bat"));    // true
        System.out.println(trie.search("bath"));   // false
    }

}

