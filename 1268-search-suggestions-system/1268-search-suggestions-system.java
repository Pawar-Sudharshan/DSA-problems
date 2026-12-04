class Solution {
    class Node {
        Node[] child;
        boolean end;

        Node() {
            child = new Node[26];
            end = false;
        }
    }

    private void insert(Node root, String word) {
        Node temp = root;

        for (char ch : word.toCharArray()) {
            int idx = ch - 'a';

            if (temp.child[idx] == null) {
                temp.child[idx] = new Node();
            }

            temp = temp.child[idx];
        }

        temp.end = true;
    }

    private void f(Node node, String prefix, List<String> subList) {
            if (subList.size() == 3) {
                return;
            }

            if (node.end) {
                subList.add(prefix);
            }

            for (int i = 0; i < 26; i++) {
                if (node.child[i] == null) {
                    continue;
                }

                char nextChar = (char) ('a' + i);
                f(node.child[i], prefix + nextChar, subList);

                if (subList.size() == 3) {
                    return;
                }
            }
        }

        public List<List<String>> suggestedProducts(String[] products, String searchWord) {
            Arrays.sort(products);

            Node root = new Node();

            for (String word : products) {
                insert(root, word);
            }

            List<List<String>> ans = new ArrayList<>();

            for (int i = 0; i < searchWord.length(); i++) {
                String prefix = searchWord.substring(0, i + 1);

                List<String> subList = new ArrayList<>();

                Node temp = root;
                boolean found = true;

                for (char ch : prefix.toCharArray()) {
                    int idx = ch - 'a';

                    if (temp.child[idx] == null) {
                        found = false;
                        break;
                    }

                    temp = temp.child[idx];
                }

                if (found) {
                    f(temp, prefix, subList);
                }

                ans.add(subList);
            }

            return ans;
        }
}