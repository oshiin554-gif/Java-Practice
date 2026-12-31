public class ShortPath {

    public static float directionEWSN(String path) {

        // Initialize starting coordinates
        int x = 0, y = 0;

        // Traverse the path and update coordinates based on direction
        for (int i = 0; i < path.length(); i++) {

            char dir = path.charAt(i);

            // Move one unit north
            if (dir == 'N') {
                y++;

            // Move one unit south
            } else if (dir == 'S') {
                y--;

            // Move one unit west
            } else if (dir == 'W') {
                x--;

            // Move one unit east
            } else if (dir == 'E') {
                x++;
            }
        }

        // Calculate the square of final coordinates
        int X2 = x * x;
        int Y2 = y * y;

        // Calculate the shortest distance using the distance formula
        return (float) Math.sqrt(X2 + Y2);
    }

    public static void main(String[] args) {

        String path = "WNEENESENNN";

        System.out.println(directionEWSN(path));
    }
}
