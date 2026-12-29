import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scn = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int n = scn.nextInt();

        System.out.print("Enter the number of columns: ");
        int m = scn.nextInt();

        int[][] arr = new int[n][m];

        System.out.println("Enter the elements of the " + n + "x" + m + " matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = scn.nextInt();
            }
        }

        System.out.print("Enter the ring number (sno): ");
        int sno = scn.nextInt();

        System.out.print("Enter the number of rotations (rno): ");
        int rno = scn.nextInt();

        ringrotate(arr, sno, rno);
        display(arr);
    }

    public static void ringrotate(int[][] arr, int sno, int rno) {
        int[] la = fill1Dfrom2D(arr, sno);
        if (la.length == 0) {
            return;
        }
        rotate1D(la, rno);
        fill2Dfrom1D(arr, la, sno);
    }

    public static int[] fill1Dfrom2D(int[][] arr, int sno) {
        int rmin = sno - 1;
        int cmin = sno - 1;
        int rmax = arr.length - sno;
        int cmax = arr[0].length - sno;

        if (rmin > rmax || cmin > cmax) {
            return new int[0];
        }

        int sz = 2 * (rmax - rmin + cmax - cmin);
        if (sz == 0) {
            sz = 1;
        }

        int[] la = new int[sz];
        int idx = 0;

        for (int row = rmin; row <= rmax && idx < sz; row++) {
            la[idx++] = arr[row][cmin];
        }
        cmin++;

        for (int col = cmin; col <= cmax && idx < sz; col++) {
            la[idx++] = arr[rmax][col];
        }
        rmax--;

        for (int row = rmax; row >= rmin && idx < sz; row--) {
            la[idx++] = arr[row][cmax];
        }
        cmax--;

        for (int col = cmax; col >= cmin && idx < sz; col--) {
            la[idx++] = arr[rmin][col];
        }

        return la;
    }

    public static void fill2Dfrom1D(int[][] arr, int[] la, int sno) {
        int rmin = sno - 1;
        int cmin = sno - 1;
        int rmax = arr.length - sno;
        int cmax = arr[0].length - sno;

        int idx = 0;
        int sz = la.length;

        for (int row = rmin; row <= rmax && idx < sz; row++) {
            arr[row][cmin] = la[idx++];
        }
        cmin++;

        for (int col = cmin; col <= cmax && idx < sz; col++) {
            arr[rmax][col] = la[idx++];
        }
        rmax--;

        for (int row = rmax; row >= rmin && idx < sz; row--) {
            arr[row][cmax] = la[idx++];
        }
        cmax--;

        for (int col = cmax; col >= cmin && idx < sz; col--) {
            arr[rmin][col] = la[idx++];
        }
    }

    public static void rotate1D(int[] la, int rno) {
        int len = la.length;
        if (len == 0) {
            return;
        }

        rno = ((rno % len) + len) % len;
        if (rno == 0) {
            return;
        }

        reverse(la, 0, len - 1);
        reverse(la, 0, rno - 1);
        reverse(la, rno, len - 1);
    }

    public static void reverse(int[] la, int left, int right) {
        while (left < right) {
            int temp = la[left];
            la[left] = la[right];
            la[right] = temp;
            left++;
            right--;
        }
    }

    public static void display(int[][] arr) {
        for (int[] row : arr) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}