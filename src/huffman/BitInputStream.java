package huffman;

import java.io.*;

public class BitInputStream implements Closeable {
    private final InputStream in;
    private int currentByte = 0;
    private int bitCount    = 0;

    public BitInputStream(InputStream in) {
        this.in = in;
    }

    // Returns 0 or 1, or -1 at EOF
    public int readBit() throws IOException {
        if (bitCount == 0) {
            currentByte = in.read();
            if (currentByte == -1) return -1;
            bitCount = 8;
        }
        bitCount--;
        return (currentByte >> bitCount) & 1;
    }

    @Override
    public void close() throws IOException { in.close(); }
}
