package ru.mephi;

public class TransferTime {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Usage: java -jar transfer-time.jar <MB> <Mbps>");
            return;
        }
        try {
            var seconds = getSeconds(Integer.parseInt(args[0]), Integer.parseInt(args[1]));

            System.out.println("Transfer time: %d s".formatted(seconds));
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    static long getSeconds(int sizeMB, int speedMbps) {
        if (sizeMB < 0 || speedMbps <= 0) {
            throw new IllegalArgumentException("Size must be non-negative and speed must be positive");
        }

        return (long)Math.ceil(sizeMB * 8.0 / speedMbps);
    }
}
