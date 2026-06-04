package huffman;

import java.util.*;

public class HuffmanTree {
    private HuffmanNode root;
    private Map<Character, String> codeMap = new HashMap<>();

    public HuffmanTree(Map<Character, Integer> freqMap) {
        PriorityQueue<HuffmanNode> pq = new PriorityQueue<>();
        for (Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
            pq.offer(new HuffmanNode(entry.getKey(), entry.getValue()));
        }

        // Edge case: single unique character
        if (pq.size() == 1) {
            HuffmanNode only = pq.poll();
            root = new HuffmanNode(only.freq, only, null);
            codeMap.put(only.ch, "0");
            return;
        }

        // Merge two smallest nodes until one remains
        while (pq.size() > 1) {
            HuffmanNode left  = pq.poll();
            HuffmanNode right = pq.poll();
            pq.offer(new HuffmanNode(left.freq + right.freq, left, right));
        }

        root = pq.poll();
        generateCodes(root, "");
    }

    private void generateCodes(HuffmanNode node, String code) {
        if (node == null) return;
        if (node.isLeaf()) {
            codeMap.put(node.ch, code.isEmpty() ? "0" : code);
            return;
        }
        generateCodes(node.left,  code + "0");
        generateCodes(node.right, code + "1");
    }

    public Map<Character, String> getCodeMap() { return codeMap; }
    public HuffmanNode getRoot()               { return root;    }
}
