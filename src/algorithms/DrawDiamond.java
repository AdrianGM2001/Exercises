/* DESCRIPTION:
   Draw a diamond made of asterisks, seven rows high and seven columns wide at its widest point,
   printing it directly to the console with loops and without storing the shape in any variable. */

package algorithms;

class DrawDiamond {

    public void draw(int[] integers) {
        /* We walk through the seven rows of the diamond with "i", from -3 (top row) to 3 (bottom row).
         * The absolute value of "i" is the distance to the central row, so it also gives us the number
         * of spaces that each side of the row needs ("halfSpaces"). */
        for (int i = -3; i <= 3; i++, System.out.println(""))
            /* Each row has 7 - halfSpaces columns: the first halfSpaces are spaces and the remaining
             * ones are asterisks. This way the diamond grows until the middle row (i = 0, seven
             * asterisks) and shrinks again in the lower half. */
            for (int j = 0, halfSpaces = i < 0 ? -i : i; j < 7 - halfSpaces; System.out.print((j < halfSpaces) ? " " : "*"), j++);
    }
}
