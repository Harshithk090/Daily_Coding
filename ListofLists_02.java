import java.util.*;

class ListofLists_02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            int[] arr = new int[n];
            int[] freq = new int[n + 1];

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
                freq[arr[i]]++;
            }

            int maxFreq = 0;

            for (int i = 1; i <= n; i++) {
                maxFreq = Math.max(maxFreq, freq[i]);
            }

            if (maxFreq == n) {
                System.out.println(0);
            } 
            else if (maxFreq < 2) {
                System.out.println(-1);
            } 
            else {
                System.out.println(n - maxFreq + 1);
            }
        }

        sc.close();
    }
}