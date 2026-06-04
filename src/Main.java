import huffman.HuffmanCompressor;
import huffman.HuffmanDecompressor;

public class Main {

    public static void main(String[] args) {
        if (args.length < 3) {
            printUsage();
            return;
        }

        String mode   = args[0].toLowerCase();
        String input  = args[1];
        String output = args[2];

        try {
            switch (mode) {
                case "compress"   -> {
                    System.out.println("Compressing: " + input);
                    new HuffmanCompressor().compress(input, output);
                }
                case "decompress" -> {
                    System.out.println("Decompressing: " + input);
                    new HuffmanDecompressor().decompress(input, output);
                }
                default -> {
                    System.out.println("Unknown mode: " + mode);
                    printUsage();
                }
            }
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static void printUsage() {
        System.out.println("=========================================");
        System.out.println("  Huffman File Compression Tool");
        System.out.println("=========================================");
        System.out.println("Usage:");
        System.out.println("  compress   <input_file>   <output.huff>");
        System.out.println("  decompress <input.huff>   <output_file>");
        System.out.println();
        System.out.println("Examples:");
        System.out.println("  compress   test/sample.txt   test/sample.huff");
        System.out.println("  decompress test/sample.huff  test/recovered.txt");
        System.out.println("=========================================");
    }
}
