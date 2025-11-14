import java.util.ArrayList;
import java.util.TreeSet;

public class Trie {

    TrieNode root;

    Trie() {
        root = new TrieNode(0);
    }   //End Constructor

    private TrieNode locus(String str) {

        TrieNode tmp = root;

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            TrieNode next = tmp.edges.get(c);

            if (next == null) {return tmp;}

            tmp = next;
        }

        return tmp;

    }   //End locus()

    public void insert(String str) {

        TrieNode parent = locus(str);

        for (int i = parent.depth; i < str.length(); i++) {
            char c = str.charAt(i);
            TrieNode child = new TrieNode(parent.depth + 1);
            parent.edges.put(c, child);
            parent = child;
        }

    }   //End insert()

    public boolean search(String str) {

        TrieNode node = locus(str);
        return node.depth == str.length();

    }   //End search()

    public static TreeSet<String> intersection(ArrayList<String> arg1, ArrayList<String> arg2) {
        Trie t = new Trie();
        for (String s : arg1)
            t.insert(s + "$");
        TreeSet<String> set = new TreeSet<>();
        for (String s : arg2)
            if (t.search(s + "$"))
                set.add(s);
        return set;
    }   //End intersection()

}   //End Class