import java.util.ArrayList;
import java.util.Arrays;

import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdDraw;
import edu.princeton.cs.algs4.StdOut;

public class BruteCollinearPoints {
    private int noOfSegments = 0;
    private Point[] pts;

    public BruteCollinearPoints(Point[] pts) {
        if (pts == null) {
            throw new IllegalArgumentException();
        }

        this.pts = pts;
        Point[] point = pts.clone();
        Arrays.sort(point);
        for (int i = 0; i < point.length; i++) {
            if (pts[i] == null)
                throw new IllegalArgumentException();
            if (i > 0 && pts[i].compareTo(pts[i - 1]) == 0) {
                throw new IllegalArgumentException();
            }
        }
    }

    public int numberOfSegments() {
        return this.noOfSegments;
    }

    public LineSegment[] segments() {
        Point[] point = pts.clone();
        Arrays.sort(point);
        int len = pts.length;
        ArrayList<LineSegment> seg = new ArrayList<>();

        for (int p = 0; p < len - 3; p++) {
            for (int q = p + 1; q < len - 2; q++) {
                double spq = point[p].slopeTo(point[q]);
                for (int r = q + 1; r < len - 1; r++) {
                    if (Double.compare(spq, point[p].slopeTo(point[r])) != 0)
                        continue;
                    for (int s = r + 1; s < len; s++) {
                        if (Double.compare(spq, point[p].slopeTo(point[s])) == 0) {
                            seg.add(new LineSegment(point[p], point[s]));
                        }
                    }
                }
            }
        }
        this.noOfSegments = seg.size();
        return seg.toArray(new LineSegment[0]);
    }

    public static void main(String[] args) {

        // read the n points from a file
        In in = new In(args[0]);
        int n = in.readInt();
        Point[] points = new Point[n];
        for (int i = 0; i < n; i++) {
            int x = in.readInt();
            int y = in.readInt();
            points[i] = new Point(x, y);
        }

        // draw the points
        StdDraw.enableDoubleBuffering();
        StdDraw.setXscale(0, 32768);
        StdDraw.setYscale(0, 32768);
        for (Point p : points) {
            p.draw();
        }
        StdDraw.show();

        // print and draw the line segments
        BruteCollinearPoints collinear = new BruteCollinearPoints(points);
        for (LineSegment segment : collinear.segments()) {
            StdOut.println(segment);
            segment.draw();
        }
        StdDraw.show();
    }
}