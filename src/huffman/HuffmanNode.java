package huffman;

public class HuffmanNode implements Comparable<HuffmanNode> {
    char ch;
    int freq;
    HuffmanNode left, right;

    // Leaf node (actual character)
    public HuffmanNode(char ch, int freq) {
        this.ch = ch;
        this.freq = freq;
    }

    // Internal node (merged, no character)
    public HuffmanNode(int freq, HuffmanNode left, HuffmanNode right) {
        this.ch = '\0';
        this.freq = freq;
        this.left = left;
        this.right = right;
    }

    public boolean isLeaf() {
        return left == null && right == null;
    }

    @Override
    public int compareTo(HuffmanNode other) {
        return this.freq - other.freq; // min-heap by frequency
    }
}
