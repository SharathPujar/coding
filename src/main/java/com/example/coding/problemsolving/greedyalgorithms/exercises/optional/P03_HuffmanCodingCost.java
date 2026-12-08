package com.example.coding.problemsolving.greedyalgorithms.exercises.optional;

/**
 * Huffman Coding — Minimum Encoded Message Length.
 *
 * Given an array frequencies representing the occurrence counts of distinct characters
 * in a message, construct an optimal prefix-free binary code (Huffman tree) and return the
 * minimum total number of bits required to encode the entire message, i.e.,
 * sum(frequencies[i] * codeLength[i]).
 *
 * Edge cases:
 * - If frequencies is empty, return 0.
 * - If frequencies has only 1 character, it still needs 1 bit per occurrence, so
 * return frequencies[0].
 *
 * Constraints:
 * - 0 <= frequencies.length <= 10^4
 * - 1 <= frequencies[i] <= 10^4
 *
 * Examples:
 * -
 * Input: frequencies = [5, 9, 12, 13, 16, 45]
 * Output: 224
 * Explanation: Repeatedly merge the two smallest nodes: 5+9=14, 12+13=25, 14+16=30, 25+30=55,
 * and 45+55=100. Summing the internal node weights gives 14 + 25 + 30 + 55 + 100 = 224 bits.
 *
 * -
 * Input: frequencies = [10, 20, 30]
 * Output: 90
 * Explanation: Merge 10+20=30 (cost 30), then merge 30+30=60 (cost 60), for a total cost of
 * 30 + 60 = 90 (code lengths 2, 2, and 1: 10*2 + 20*2 + 30*1 = 90).
 *
 * Technique: Huffman Tree / Min-Heap Greedy Merging — "3. Encoding & Compression" in
 * GreedyAlgorithms.md.
 */
public class P03_HuffmanCodingCost {

    /**
     * Returns the minimum total bit length of the Huffman-encoded message.
     *
     * @param frequencies positive character frequencies
     * @return minimum total encoded bits
     */
    public static int minEncodedBits(int[] frequencies) {
        // TODO: Use a min-heap (PriorityQueue) to repeatedly merge the two smallest frequencies.
        return 0;
    }

    private static void check(String name, int[] frequencies, int expected) {
        int actual = minEncodedBits(frequencies);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("classic 6-char alphabet", new int[]{5, 9, 12, 13, 16, 45}, 224);
        check("3-char alphabet", new int[]{10, 20, 30}, 90);
        check("equal frequencies", new int[]{1, 1, 1, 1}, 8);
        check("single character", new int[]{7}, 7);
        check("empty alphabet", new int[]{}, 0);
    }
}
