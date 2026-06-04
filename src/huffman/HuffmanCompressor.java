package huffman;

import java.io.*;
import java.util.*;

public class HuffmanCompressor {

    public void compress(String inputPath, String outputPath) throws IOException {
        byte[] data = new FileInputStream(inputPath).readAllBytes();

        if (data.length == 0) {
            System.out.println("Error: Input file is empty.");
            return;
        }

        // Step 1: Count character frequencies
        Map<Character, Integer> freqMap = new HashMap<>();
        for (byte b : data) {
            char c = (char)(b & 0xFF);
            freqMap.merge(c, 1, Integer::sum);
        }

        // Step 2: Build Huffman tree and get code map
        HuffmanTree tree    = new HuffmanTree(freqMap);
        Map<Character, String> codeMap = tree.getCodeMap();

        // Step 3: Write compressed file
        // File format:
        //   [int]  freqMap size
        //   [char][int] x N  — frequency table entries
        //   [int]  original byte count
        //   [int]  padding bits added at end
        //   [bits] encoded data

        // We need to know padding before writing, so encode to a temp bit buffer first
        StringBuilder encoded = new StringBuilder();
        for (byte b : data) {
            encoded.append(codeMap.get((char)(b & 0xFF)));
        }

        int totalBits = encoded.length();
        int padding   = (8 - (totalBits % 8)) % 8;

        try (DataOutputStream dos = new DataOutputStream(
                new BufferedOutputStream(new FileOutputStream(outputPath)))) {

            // Write frequency table header
            dos.writeInt(freqMap.size());
            for (Map.Entry<Character, Integer> e : freqMap.entrySet()) {
                dos.writeChar(e.getKey());
                dos.writeInt(e.getValue());
            }

            // Write metadata
            dos.writeInt(data.length);  // original byte count
            dos.writeInt(padding);       // bits padded at end

            // Write encoded bits
            BitOutputStream bos = new BitOutputStream(dos);
            bos.writeBits(encoded.toString());
            bos.close();
        }

        printStats(inputPath, outputPath);
    }

    private void printStats(String inPath, String outPath) throws IOException {
        long original   = new File(inPath).length();
        long compressed = new File(outPath).length();
        double ratio    = 100.0 * (1.0 - (double) compressed / original);
        System.out.println("---------------------------------------");
        System.out.printf("Original size   : %,d bytes%n", original);
        System.out.printf("Compressed size : %,d bytes%n", compressed);
        System.out.printf("Space saved     : %.1f%%%n", ratio);
        System.out.println("Output          : " + outPath);
        System.out.println("---------------------------------------");
    }
}
