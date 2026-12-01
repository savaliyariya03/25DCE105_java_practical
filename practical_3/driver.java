public class driver {
    public static void main(String[] args) {
        point[] points={ new point(1, 2), new point(3, 4), new point(1, 2), new point(5, 6), new point(3, 4)};
        int district = 0;
        for (int i = 0; i < points.length; i++) {
            boolean seenBefore = false;
            for(int j = 1 ; j < i ; j++)
            {
                if(points[i].equals(points[j]))
                {
                    seenBefore = true;
                    break;
                }
                if(!(seenBefore))
                {
                    district++;
                }
            }
        }
        System.out.println("points: ");
        for(point p: points)
        {
            System.out.println(" " + p);
        }
        System.out.println("District = " + district);
    }
}
