import java.util.*;

class Point {
    double x, y;
    int cluster;

    Point(double x, double y) {
        this.x = x;
        this.y = y;
        this.cluster = -1; // unassigned
    }
}

public class KMeansClustering {

    public static void kMeans(List<Point> points, List<Point> centroids) {
        boolean changed;

        do {
            changed = false;

            // Assignment step
            for (Point p : points) {
                int bestCluster = -1;
                double bestDistance = Double.MAX_VALUE;

                for (int i = 0; i < centroids.size(); i++) {
                    double distance = distance(p, centroids.get(i));
                    if (distance < bestDistance) {
                        bestDistance = distance;
                        bestCluster = i;
                    }
                }

                if (p.cluster != bestCluster) {
                    p.cluster = bestCluster;
                    changed = true;
                }
            }

            // Update step
            int k = centroids.size();
            double[] sumX = new double[k];
            double[] sumY = new double[k];
            int[] count = new int[k];

            for (Point p : points) {
                sumX[p.cluster] += p.x;
                sumY[p.cluster] += p.y;
                count[p.cluster]++;
            }

            for (int i = 0; i < k; i++) {
                if (count[i] > 0) {
                    centroids.get(i).x = sumX[i] / count[i];
                    centroids.get(i).y = sumY[i] / count[i];
                }
            }

        } while (changed);

        // Print final clusters
        for (int i = 0; i < points.size(); i++) {
            System.out.printf("Point (%.1f, %.1f) is in cluster %d\n", points.get(i).x, points.get(i).y, points.get(i).cluster);
        }

        for (int i = 0; i < centroids.size(); i++) {
            System.out.printf("Final centroid %d: (%.2f, %.2f)\n", i, centroids.get(i).x, centroids.get(i).y);
        }
    }

    private static double distance(Point a, Point b) {
        return Math.sqrt(Math.pow(a.x - b.x, 2) + Math.pow(a.y - b.y, 2));
    }

    public static void main(String[] args) {
        List<Point> points = Arrays.asList(
            new Point(6,8),
            new Point(5,10),
            new Point(7,11),
            new Point(15,2),
            new Point(15,5)
        );

        List<Point> centroids = Arrays.asList(
            new Point(6,8),
            new Point(5,10)
        );

        kMeans(points, centroids);
    }
}
