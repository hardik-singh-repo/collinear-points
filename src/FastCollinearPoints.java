import java.util.ArrayList;
import java.util.Arrays;

import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdDraw;
import edu.princeton.cs.algs4.StdOut;

public class FastCollinearPoints {
    private int noOfSegments = 0;
    private Point[] points;

    public FastCollinearPoints(Point[] points) {
        if (points == null)
            throw new IllegalArgumentException();

        // check for duplicates
        Point[] pts = points.clone();
        Arrays.sort(pts);
        for (int i = 1; i < pts.length; i++) {
            if (pts[i] == null)
                throw new IllegalArgumentException();
            if (pts[i].compareTo(pts[i - 1]) == 0) {
                throw new IllegalArgumentException();
            }
        }

        this.points = pts;
        this.noOfSegments = 0;
    }

    public int numberOfSegments() {
        return this.noOfSegments;
    }

    public LineSegment[] segments() {
        Point[] base = points.clone();
        int len = points.length;
        ArrayList<LineSegment> seg = new ArrayList<>();

        // choose a point p as origin and find its slope with rest of the items in
        // array.
        for (int i = 0; i < len; i++) {
            Point p = base[i];
            Point[] aux = base.clone();
            Arrays.sort(aux, p.slopeOrder());

            int j = 1;
            while (j < len) {
                int start = j;
                double slope = p.slopeTo(aux[j]);
                // look for all the elements with same slope.
                while (j < len && Double.compare(p.slopeTo(aux[j]), slope) == 0)
                    j++;

                int runLen = j - start;
                if (runLen >= 3) {
                    Point min = p, max = p;
                    // finding the min to remove duplicate entries in segment.
                    for (int k = start; k < j; k++) {
                        if (aux[k].compareTo(min) < 0)
                            min = aux[k];
                        if (aux[k].compareTo(max) > 0)
                            max = aux[k];
                    }

                    if (p.compareTo(min) == 0) {
                        seg.add(new LineSegment(min, max));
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
        FastCollinearPoints collinear = new FastCollinearPoints(points);
        for (LineSegment segment : collinear.segments()) {
            StdOut.println(segment);
            segment.draw();
        }
        StdDraw.show();
    }
}
