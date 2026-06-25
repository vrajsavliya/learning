public class pattern {
    public static void main(String[] args) {
        /*
         * for (int j = 0; j <= 4; j++) {
         * String row = "";
         * for (int i = 0; i <= 5; i++) {
         * row += "*";
         * }
         * System.out.println(row);
         * }
         */

        // this has two soln
        /*
         * for (int j = 1; j <= 5; j++) {
         * String row = "";
         * for (int i = 1; i <= j; i++) {
         * row += "*";
         * }
         * System.out.println(row);
         * }
         * 
         * for (int j = 1; j <= 5; j++) {
         * for (int i = 1; i <= j; i++) {
         * System.out.print("*");
         * }
         * System.out.print("\n");
         * }
         */

        /*
         * for (int j = 1; j <= 5; j++) {
         * for (int i = 1; i <= j; i++) {
         * System.out.print(i + "");
         * }
         * System.out.print("\n");
         * }
         */

        /*
         * for (int j = 1; j <= 5; j++) {
         * for (int i = 1; i <= j; i++) {
         * System.out.print(j + "");
         * }
         * System.out.print("\n");
         * }
         */

        /*
         * for (int j = 5; j >= 1; j--) {
         * for (int i = j; i >= 1; i--) {
         * System.out.print(i + "");
         * }
         * System.out.print("\n");
         * }
         */

        /*
         * for (int j = 0; j <= 6; j++) {
         * for (int i = 5; i >= j; i--) {
         * System.out.print(" ");
         * }
         * for (int q = 1; q <= j; q++) {
         * System.out.print("*");
         * }
         * System.out.print("\n");
         * }
         */

        /*
         * int row = 6;
         * 
         * for (int j = 0; j <= row; j++) {
         * for (int i = 5; i >= j; i--) {
         * System.out.print(" ");
         * }
         * for (int q = 1; q <= j; q++) {
         * System.out.print("*");
         * }
         * for (int i = 1; i < j; i++) {
         * System.out.print("*");
         * }
         * System.out.print("\n");
         * }
         */

        /*
         * int row = 6;
         * 
         * for (int j = 0; j <= row; j++) {
         * for (int i = 0; i <= j; i++) {
         * System.out.print(" ");
         * }
         * for (int q = row - 1; q >= j; q--) {
         * System.out.print("*");
         * }
         * for (int r = row - 2; r >= j; r--) {
         * System.out.print("*");
         * }
         * System.out.print("\n");
         * }
         */

        /*
         * int row = 6;
         * 
         * for (int j = 0; j <= row; j++) {
         * for (int i = 5; i >= j; i--) {
         * System.out.print(" ");
         * }
         * for (int q = 1; q <= j; q++) {
         * System.out.print("*");
         * }
         * for (int i = 1; i < j; i++) {
         * System.out.print("*");
         * }
         * System.out.print("\n");
         * }
         * for (int j = 0; j <= row; j++) {
         * for (int i = 0; i < j; i++) {
         * System.out.print(" ");
         * }
         * for (int q = row - 1; q >= j; q--) {
         * System.out.print("*");
         * }
         * for (int r = row - 2; r >= j; r--) {
         * System.out.print("*");
         * }
         * System.out.print("\n");
         * }
         * }
         * }
         */

        int row = 6;

        for (int j = 0; j <= (2 * row - 1); j++) {
            if (row > j) {
                for (int i = 0; i <= j; i++) {
                    System.out.print("*");
                }
                System.out.print("\n");
            } else {
                for (int r = (2 * row - j) - 1; r >= 1; r--) {
                    System.out.print("*");
                }
                System.out.print("\n");

            }
        }

    }

}
