package huffman;

import java.io.*;

public class BitOutputStream implements Closeable {
    private final OutputStream out;
    private int currentByte = 0;
    private int bitCount    = 0;

    public BitOutputStream(OutputStream out) {
        this.out = out;
    }

    public void writeBit(int bit) throws IOException {
        currentByte = (currentByte << 1) | (bit & 1);
        bitCount++;
        if (bitCount == 8) flushByte();
    }

    public void writeBits(String bits) throws IOException {
        for (char b : bits.toCharArray()) writeBit(b - '0');
    }

    // Returns how many padding bits were added (0-7), stored in file header
    public int close() throws IOException {
        int padding = 0;
        if (bitCount > 0) {
            padding = 8 - bitCount;
            while (bitCount < 8) writeBit(0); // pad with zeros
        }
        out.close();
        return padding;
    }

    private void flushByte() throws IOException {
        out.write(currentByte);
        currentByte = 0;
        bitCount    = 0;
    }
}
