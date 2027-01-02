class Solution {
    public int findNthDigit(int n) {
        long digits = 1;     // Current number ke digits ki length (1, 2, 3...)
        long count = 9;      // Is digit-length ke total numbers (9, 90, 900...)
        long start = 1;      // Is range ka pehla number (1, 10, 100...)

        // Step 1: Nikaalo ki nth digit kis digit-length ke range mein hai
        while (n > digits * count) {
            n -= digits * count;
            digits++;
            count *= 10;
            start *= 10;
        }

        // Step 2: Exact number aur uske andar ka digit index nikaalo
        start += (n - 1) / digits;
        String numStr = Long.toString(start);
        return numStr.charAt((int) ((n - 1) % digits)) - '0';
    }
}