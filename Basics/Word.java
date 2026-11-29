import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.Scanner;

public class Word{
    private static final String CYAN = "\u001B[96m";
    private static final String RESET = "\u001B[0m";
    private static final int FONT_SIZE = 18;
    private static final int PIXEL_THRESHOLD = 80;

    public static void main(String[] args) {
        String word = readWord(args);

        if (word.isBlank()) {
            System.out.println("Please enter at least one character.");
            return;
        }

        System.out.println(render(word));
    }

    private static String readWord(String[] args) {
        if (args.length > 0) {
            return String.join(" ", args);
        }

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a word: ");
        return scanner.nextLine();
    }

    public static String render(String text) {
        Font font = new Font(Font.MONOSPACED, Font.BOLD, FONT_SIZE);
        BufferedImage image = createTextImage(text, font);
        StringBuilder art = new StringBuilder();

        for (int y = 0; y < image.getHeight(); y += 2) {
            art.append(CYAN);

            for (int x = 0; x < image.getWidth(); x++) {
                boolean topPixel = isVisible(image, x, y);
                boolean bottomPixel = isVisible(image, x, y + 1);

                if (topPixel && bottomPixel) {
                    art.append('\u2588'); // Full block
                } else if (topPixel) {
                    art.append('\u2580'); // Upper half block
                } else if (bottomPixel) {
                    art.append('\u2584'); // Lower half block
                } else {
                    art.append(' ');
                }
            }

            art.append(RESET).append(System.lineSeparator());
        }

        return art.toString().stripTrailing();
    }

    private static BufferedImage createTextImage(String text, Font font) {
        BufferedImage measuringImage = new BufferedImage(
                1, 1, BufferedImage.TYPE_BYTE_GRAY);
        Graphics2D measuringGraphics = measuringImage.createGraphics();
        measuringGraphics.setFont(font);
        FontMetrics metrics = measuringGraphics.getFontMetrics();

        int width = Math.max(1, metrics.stringWidth(text) + 2);
        int height = Math.max(1, metrics.getHeight() + 2);
        int baseline = metrics.getAscent() + 1;
        measuringGraphics.dispose();

        BufferedImage image = new BufferedImage(
                width, height, BufferedImage.TYPE_BYTE_GRAY);
        Graphics2D graphics = image.createGraphics();
        graphics.setColor(Color.BLACK);
        graphics.fillRect(0, 0, width, height);
        graphics.setColor(Color.WHITE);
        graphics.setFont(font);
        graphics.setRenderingHint(
                RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        graphics.drawString(text, 1, baseline);
        graphics.dispose();

        return image;
    }

    private static boolean isVisible(BufferedImage image, int x, int y) {
        if (y >= image.getHeight()) {
            return false;
        }

        return image.getRaster().getSample(x, y, 0) >= PIXEL_THRESHOLD;
    }
}
