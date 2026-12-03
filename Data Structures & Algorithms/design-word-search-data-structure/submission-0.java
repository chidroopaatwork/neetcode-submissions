class WordDictionary {

    private static class WordNode {
        Map<Character, WordNode> children = new HashMap<>();
        boolean isWord;
    }

    private WordNode root;

    public WordDictionary() {
       root = new WordNode();
    }

    public void addWord(String word) {
       WordNode node = root;

       for (char ch : word.toCharArray()) {
          if (node.children.get(ch) == null) {
            node.children.put(ch, new WordNode());
          }
          node = node.children.get(ch);
       }

       node.isWord = true;
    }

   public boolean search(String word) {
        return matches(root, word, 0);
    }

    private boolean matches(WordNode node, String word, int index) {
        if (index == word.length()) {
            return node.isWord;
        }

        char ch = word.charAt(index);

        if (ch == '.') {
            for (WordNode child : node.children.values()) {
                if (matches(child, word, index + 1)) {
                    return true;
                }
            }
            return false;
        }

        WordNode child = node.children.get(ch);
        return child != null && matches(child, word, index + 1);
    }
}
