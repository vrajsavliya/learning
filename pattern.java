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

        /*
         * int row = 6;
         * 
         * for (int j = 0; j <= (2 * row - 1); j++) {
         * if (row > j) {
         * for (int i = 0; i <= j; i++) {
         * System.out.print("*");
         * }
         * System.out.print("\n");
         * } else {
         * for (int r = (2 * row - j) - 1; r >= 1; r--) {
         * System.out.print("*");
         * }
         * System.out.print("\n");
         * 
         * }
         * }
         */

        /*
         * int start = 1;
         * for (int j = 1; j <= 5; j++) {
         * if (j % 2 == 0) {
         * start = 1;
         * } else {
         * start = 0;
         * }
         * 
         * for (int i = 1; i <= j; i++) {
         * System.out.print(start = 1 - start);
         * }
         * System.out.print("\n");
         * }
         */

        /*
         * int r = 5;
         * for (int j = 1; j <= r; j++) {
         * for (int i = 1; i <= j; i++) {
         * System.out.print(i);
         * }
         * for (int q = 1; q <= 2 * (r - j); q++) {
         * System.out.print(" ");
         * }
         * for (int d = j; d > 0; d--) {
         * System.out.print(d);
         * }
         * System.out.print("\n");
         * }
         */

        /*
         * int r = 5;
         * int number = 1;
         * for (int j = 1; j <= r; j++) {
         * for (int i = 1; i <= j; i++) {
         * System.out.print(number + " ");
         * number++;
         * }
         * System.out.print("\n");
         * 
         * }
         */

        /*
         * int r = 5;
         * for (int j = 1; j <= r; j++) {
         * for (char ch = 'A'; ch <= 'A' + j; ch++) {
         * System.out.print(ch + ' ');
         * }
         * System.out.print("\n");
         * }
         */

        /*
         * int r = 5;
         * for (int j = 0; j < r; j++) {
         * for (char ch = 'A'; ch <= 'A' + j; ch++) {
         * System.out.print(ch + " ");
         * }
         * System.out.print("\n");
         * }
         */

        /*
         * int r = 5;
         * for (int j = r; j >= 0; j--) {
         * for (char ch = 'A'; ch <= 'A' + j; ch++) {
         * System.out.print(ch + " ");
         * }
         * System.out.print("\n");
         * }
         */

        /*
         * int r = 5;
         * for (int j = 0; j < r; j++) {
         * char ch = 'A';
         * for (int i = 0; i <= j; i++) {
         * System.out.print(ch + j);
         * }
         * System.out.print("\n");
         * }
         */

        /*
         * int r = 5;
         * for (int j = 0; j < r; j++) {
         * char ch = 'A';
         * for (int i = 0; i <= j; i++) {
         * System.out.print((char) (ch + j));
         * }
         * System.out.print("\n");
         * }
         */

        /*
         * int f = 5;
         * for (int j = 0; j <= f; j++) {
         * for (int i = f - j; i >= 1; i--) {
         * System.out.print(" ");
         * }
         * char ch = 'A';
         * for (int a = 0; a <= 2 * (j - 1); a++) {
         * if (a < j) {
         * System.out.print(ch);
         * ch++;
         * } else {
         * System.out.print((char) (ch - 2));
         * ch--;
         * }
         * }
         * for (int q = f - j; q >= 1; q--) {
         * System.out.print(" ");
         * }
         * System.out.print("\n");
         * }
         */

        int f = 6;
        for (int j = 0; j <= f; j++) {
            for (char ch = (char) ('f' - j); ch <= 'f'; ch++) {
                System.out.print(ch + " ");
            }
            System.out.print("\n");

        }
    }

}
