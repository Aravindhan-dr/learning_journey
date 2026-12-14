public class comparisionofString {
    public static void main(String[] args) {
        int iterations = 100_000;
        long startTime, endTime;

        // 1. Testing String
        startTime = System.nanoTime();
        String str = "Java Sundaresan";
        endTime = System.nanoTime();
        System.out.println("String time: " + (endTime - startTime) / 1_000_000 + " ms");

        // 2. Testing StringBuffer
        startTime = System.nanoTime();
        StringBuffer sbf = new StringBuffer();
        for (int i = 0; i < iterations; i++) {
            sbf.append("a"); // Modifies the same object with thread synchronization
        }
        endTime = System.nanoTime();
        System.out.println("StringBuffer time: " + (endTime - startTime) / 1_000_000 + " ms");

        // 3. Testing StringBuilder
        startTime = System.nanoTime();
        StringBuilder sbd = new StringBuilder();
        for (int i = 0; i < iterations; i++) {
            sbd.append("a"); // Modifies the same object without synchronization
        }
        endTime = System.nanoTime();
        System.out.println("StringBuilder time: " + (endTime - startTime) / 1_000_000 + " ms");
    }
}
