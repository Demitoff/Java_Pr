package pr4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();

        for (int test = 0; test < t; test++) {
            int n = sc.nextInt();
            int m = sc.nextInt();

            String p = sc.next(); // next() сам пропустит пробелы и прочитает слово
            String q = sc.next();

            int[] cnt = new int[26];

            for (char c : p.toCharArray()) {
                cnt[c - 'a']++;
            }

            for (char c : q.toCharArray()) {
                cnt[c - 'a']--;
            }

            boolean ok = true;

            for (int i = 0; i < 26; i++) {
                if (cnt[i] < 0) {
                    ok = false;
                    break;
                }
            }

            if (ok) {
                for (int i = 0; i < 26; i++) {
                    int need = 0;
                    if (i == 's' - 'a' || i == 'i' - 'a' || i == 'x' - 'a') {
                        need = 1;
                    }
                    if (cnt[i] != need) {
                        ok = false;
                        break;
                    }
                }
            }

            System.out.println(ok ? "YES" : "NO");
        }
    }
}