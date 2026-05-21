import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class ChamferDistance {

    // Read image
    static BufferedImage readImage(String path) throws Exception {
        return ImageIO.read(new File(path));
    }

    // Convert image to binary image
    static int[][] imageToBinary(BufferedImage img) {

        int width = img.getWidth();
        int height = img.getHeight();

        int[][] binary = new int[height][width];

        for (int y = 0; y < height; y++) {

            for (int x = 0; x < width; x++) {

                int rgb = img.getRGB(x, y);

                int r = (rgb >> 16) & 0xff;
                int g = (rgb >> 8) & 0xff;
                int b = rgb & 0xff;

                int gray = (r + g + b) / 3;

                // Threshold
                if (gray < 128) {
                    binary[y][x] = 1;
                } else {
                    binary[y][x] = 0;
                }
            }
        }

        return binary;
    }

    // Chamfer Distance
    static double chamferDistance(int[][] img1, int[][] img2) {

        int height = img1.length;
        int width = img1[0].length;

        double totalDistance = 0;
        int count = 0;

        for (int y1 = 0; y1 < height; y1++) {

            for (int x1 = 0; x1 < width; x1++) {

                if (img1[y1][x1] == 1) {

                    double minDistance = Double.MAX_VALUE;

                    for (int y2 = 0; y2 < height; y2++) {

                        for (int x2 = 0; x2 < width; x2++) {

                            if (img2[y2][x2] == 1) {

                                double dx = x1 - x2;
                                double dy = y1 - y2;

                                double distance = Math.sqrt(dx * dx + dy * dy);

                                if (distance < minDistance) {
                                    minDistance = distance;
                                }
                            }
                        }
                    }

                    totalDistance += minDistance;
                    count++;
                }
            }
        }

        if (count == 0) {
            return 0;
        }

        return totalDistance / count;
    }

    // Main
    public static void main(String[] args) {

        try {

            // Your image file names
            String imagePath1 = "001.jpg";
            String imagePath2 = "002.jpg";

            BufferedImage image1 = readImage(imagePath1);
            BufferedImage image2 = readImage(imagePath2);

            int[][] binary1 = imageToBinary(image1);
            int[][] binary2 = imageToBinary(image2);

            double result = chamferDistance(binary1, binary2);

            System.out.println("=================================");
            System.out.println("      Chamfer Distance Result");
            System.out.println("=================================");
            System.out.println("Image 1 : " + imagePath1);
            System.out.println("Image 2 : " + imagePath2);
            System.out.println("Chamfer Distance = " + result);
            System.out.println("=================================");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}