class Trie {
    class Node {
        Node[] child;
        boolean isEnd;

        Node() {
            child = new Node[26];
            isEnd = false;
        }
    }

    Node root;

    public Trie() {
        root = new Node();
    }

    public void insert(String word) {
        Node temp = root;

        for (char ch : word.toCharArray()) {
            int idx = ch - 'a';

            if (temp.child[idx] == null) {
                temp.child[idx] = new Node();
            }

            temp = temp.child[idx];
        }

        temp.isEnd = true;
    }

    public boolean search(String word) {
        Node temp = root;

        for (char ch : word.toCharArray()) {
            int idx = ch - 'a';

            if (temp.child[idx] == null) {
                return false;
            }

            temp = temp.child[idx];
        }

        return temp.isEnd;
    }

    public boolean startsWith(String prefix) {
        Node temp = root;

        for (char ch : prefix.toCharArray()) {
            int idx = ch - 'a';

            if (temp.child[idx] == null) {
                return false;
            }

            temp = temp.child[idx];
        }

        return true;
    }
}