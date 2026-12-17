public class ChristmasTree {
    private static final String RESET = "\033[0m";
    private static final String GREEN = "\033[32m";
    private static final String YELLOW = "\033[33m";
    private static final String BROWN = "\033[38;5;130m";
    private static final String[] BULB_COLORS = {
        "\033[31m", "\033[33m", "\033[34m", "\033[35m", "\033[36m"
    };
    private static final int HEIGHT = 12;
    private static final int LINES = HEIGHT + 5;

    public static void main(String[] args) throws InterruptedException {
        int frame = 0;
        
        drawTree(frame);

        while (true) {
            Thread.sleep(400);
            frame = (frame + 1) % (BULB_COLORS.length * 2);
            System.out.print("\033[" + LINES + "A");
            drawTree(frame);
        }
    }

    private static void drawTree(int frame) {
        System.out.println(" ".repeat(HEIGHT) + YELLOW + "*" + RESET);
        for (int row = 0; row < HEIGHT; row++) {
            System.out.print(" ".repeat(HEIGHT - row));
            for (int col = 0; col <= row * 2; col++) {
                if ((row * 17 + col * 13) % 11 == 0 && row > 1) {
                    int phase = frame + row * 3 + col;
                    String color = phase % 2 == 0
                        ? BULB_COLORS[(phase / 2) % BULB_COLORS.length]
                        : GREEN;
                    System.out.print(color + "o");
                } else {
                    System.out.print(GREEN + "^");
                }
            }
            System.out.println(RESET);
        }
        for (int i = 0; i < 2; i++) {
            System.out.println(" ".repeat(HEIGHT - 1) + BROWN + "|||" + RESET);
        }
        System.out.println();
        System.out.println("   " + YELLOW + "GOD JUL ÖNSKAR YRGO" + RESET);
        System.out.flush();
    }
}
