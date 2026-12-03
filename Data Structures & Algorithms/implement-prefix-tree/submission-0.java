class PrefixTree {

    private static class Node {
        Map<Character, Node> children = new HashMap<>();
        boolean isWord;
    }

    private final Node root;

    public PrefixTree() {
        root = new Node();
    }

    public void insert(String word) {
        //initialise a cursor to keep traversing and adding
       Node node = root;

       //iterate through the characters
       for (char ch : word.toCharArray()){
           if (!node.children.containsKey(ch)) {
             node.children.put(ch, new Node()); // add new node to the node's children if it doesn't exist
           }
           node = node.children.get(ch);
       }

       node.isWord = true; //mark the end node after all chars are traversed
    }

    public boolean search(String word) {
        Node node = findNode(word);
        return node != null && node.isWord;
    }

    public boolean startsWith(String prefix) {
        return findNode(prefix) != null;
    }

    public Node findNode(String text) {
        Node node = root;

        for (char ch : text.toCharArray()) {
            node = node.children.get(ch);

            if (node == null) {
                return null;
            }
        }

        return node;
    }
}
