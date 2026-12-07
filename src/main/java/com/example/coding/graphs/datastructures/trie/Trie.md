# Trie

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/47677582

## Concept

Trie is a rooted tree that stores a set of strings. Each string starts at the root, and each edge in the tree represents a single character.

_(image: image - see Confluence page)_

### Implementation

#### Node

In the node, we will keep edges starting there and a Boolean marking the end of the word.

```java
class TrieNode {
    Map<Character, TrieNode> edges;
    boolean isWordEnd;
    
    TrieNode() {
        this.children = new HashMap<>();
        this.isWordEnd = false;
    }
}
```

#### Insert

We start from the root, iterate over the characters of the new word, and move along the nodes and edges, creating them when needed. Here is the full code:

```java
public void insert(TrieNode root, String word) {
    TrieNode currentNode = root;
    for (char ch : word.toCharArray()) {
        if (!currentNode.edges.containsKey(ch)) {
            currentNode.edges.put(ch, new TrieNode());
        }
        currentNode = currentNode.edges.get(ch);
    }
    currentNode.isWordEnd = true;
}
```

#### Search

We start from the root, iterate over the characters of the new word, and move along nodes and edges of the Trie. If we try to move along the edge that doesn't exist, we return false. In the end, we also need to check if a word ends in the node we are currently in.

```java
public boolean search(TrieNode root, String word) {
    TrieNode currentNode = root;
    for (char ch : word.toCharArray()) {
        if (!currentNode.edges.containsKey(ch)) {
            return false;
        }
        currentNode = currentNode.edges.get(ch);
    }
    return currentNode.isWordEnd;
}
```

## Usages

#### Autocomplete Systems

- Description: Tries are commonly used in autocomplete systems where you need to quickly suggest completions for a given prefix. For example, in search engines or text editors, when a user starts typing a word, the system can suggest possible completions based on the prefix.
- Operation: Given a prefix, the Trie can traverse from the root to the node corresponding to the last character of the prefix. From there, it can list all possible completions by exploring the subtree.

#### Spell Checkers

- Description: Spell checkers use Tries to store a dictionary of valid words. When a word is typed, the spell checker can efficiently check if the word exists in the dictionary and suggest corrections if it doesn't.
- Operation: The Trie checks for the presence of the word by traversing from the root to the node representing the last character of the word. If it reaches the end and the node marks the end of a word, the word is valid.

#### Longest Prefix Matching

- Description: In networking, Tries can be used to perform longest prefix matching, which is critical for routing IP addresses. The routing table can be stored in a Trie where each path from the root represents a possible IP address prefix.
- Operation: To find the longest matching prefix for an IP address, you traverse the Trie, matching each bit of the IP address until you can no longer match. The longest matched path gives the prefix.

#### Word Search in Grids

- Description: Tries are used in solving word search problems, where you need to find all words from a dictionary that can be formed by a sequence of adjacent letters in a grid.
- Operation: A Trie is constructed with all the words from the dictionary. Then, for each cell in the grid, a depth-first search (DFS) is performed, traversing the Trie as you go, checking if you can form a word starting from that cell.

#### Data Compression

- Description: Tries can be used in data compression algorithms, such as the PATRICIA trie, where common prefixes in data are shared, reducing the overall storage space required.
- Operation: By representing common prefixes only once, a Trie can significantly reduce the space needed to store large sets of strings with common prefixes.

#### Dictionary Implementation

- Description: Tries are used to implement dictionaries that allow for fast insertion, deletion, and lookup of words.
- Operation: Insertions and lookups in a Trie are performed by traversing down the tree from the root, following nodes corresponding to each character of the word.

#### IP Routing

- Description: In network routers, Tries are used to store routing tables that map IP address prefixes to forwarding paths.
- Operation: For an incoming packet, the router looks up the destination IP address in the Trie to find the longest prefix match, which determines the next hop for the packet.

#### Palindrome Pair Detection

- Description: Tries can be used to efficiently detect pairs of words that form palindromes when concatenated.
- Operation: You can insert words into a Trie, and then for each word, check if the Trie contains a matching word that forms a palindrome with it by checking all possible suffixes.

#### Search Engine Indexing

- Description: Search engines use Tries to index and search through large volumes of text data, allowing for quick retrieval of documents containing specific terms or prefixes.
- Operation: Each word in the document corpus can be stored in a Trie, with nodes representing different terms. The search engine can then quickly retrieve all documents containing a specific term or prefix.

