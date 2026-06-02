class FenwickBuggy {

    int[] bit;
    int n;

    FenwickBuggy(int n) {
        this.n = n;
        this.bit = new int[n + 1];
    }

    long prefixSum(int i) {
        long s = 0;

        while (i > 0) {
            s += bit[i];
            i -= (i & -i); // FIXED
        }

        return s;
    }

    void pointUpdate(int i, int delta) {
        while (i <= n) {
            bit[i] += delta;
            i += i & -i;
        }
    }

    public static void main(String[] args) {

        FenwickBuggy fen = new FenwickBuggy(15);

        int[] orders = {
            0,120,80,0,240,150,60,0,0,
            350,0,110,95,70,0,0
        };

        for (int i = 1; i <= 15; i++) {
            fen.pointUpdate(i, orders[i]);
        }

        long p12 = fen.prefixSum(12);
        long p4 = fen.prefixSum(4);

        System.out.println("prefix(12) = " + p12);
        System.out.println("prefix(4) = " + p4);
        System.out.println("Orders Day 5-12 = " + (p12 - p4));
    }
}