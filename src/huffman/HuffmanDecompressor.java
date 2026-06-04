package huffman;

import java.io.*;
import java.util.*;

public class HuffmanDecompressor {

    public void decompress(String inputPath, String outputPath) throws IOException {
        try (DataInputStream dis = new DataInputStream(
                new BufferedInputStream(new FileInputStream(inputPath)))) {

            // Read frequency table and rebuild tree
            int tableSize = dis.readInt();
            Map<Character, Integer> freqMap = new HashMap<>();
            for (int i = 0; i < tableSize; i++) {
                char ch   = dis.readChar();
                int  freq = dis.readInt();
                freqMap.put(ch, freq);
            }

            int originalLength = dis.readInt();
            int padding        = dis.readInt();

            HuffmanTree tree   = new HuffmanTree(freqMap);
            HuffmanNode root   = tree.getRoot();

            // Decode bits by traversing the Huffman tree
            BitInputStream bis = new BitInputStream(dis);
            try (FileOutputStream fos = new FileOutputStream(outputPath)) {
                HuffmanNode current = root;
                int decoded = 0;
                int bit;

                while (decoded < originalLength) {
                    bit = bis.readBit();
                    if (bit == -1) break;

                    // Navigate tree
                    if (root.isLeaf()) {
                        // Single unique character edge case
                        fos.write(root.left.ch);
                        decoded++;
                        continue;
                    }

                    current = (bit == 0) ? current.left : current.right;
                    if (current != null && current.isLeaf()) {
                        fos.write(current.ch);
                        current = root;
                        decoded++;
                    }
                }
            }
            bis.close();
        }

        System.out.println("---------------------------------------");
        System.out.println("Decompressed to : " + outputPath);
        System.out.printf("Recovered size  : %,d bytes%n", new File(outputPath).length());
        System.out.println("---------------------------------------");
    }
}
