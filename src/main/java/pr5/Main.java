package pr5;

import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();

        // Читаем t, пропуская пустые строки
        String firstLine = br.readLine();
        while (firstLine != null && firstLine.trim().isEmpty()) {
            firstLine = br.readLine();
        }
        int t = Integer.parseInt(firstLine.trim());

        for (int test = 0; test < t; test++) {
            // Читаем строку с n и m, пропуская пустые строки
            String line = br.readLine();
            while (line != null && line.trim().isEmpty()) {
                line = br.readLine();
            }

            StringTokenizer st = new StringTokenizer(line.trim());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            // Читаем p и q, пропуская пустые строки
            String p = br.readLine().trim();
            while (p.isEmpty()) p = br.readLine().trim();

            String q = br.readLine().trim();
            while (q.isEmpty()) q = br.readLine().trim();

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
                    int need = (i == 's' - 'a' || i == 'i' - 'a' || i == 'x' - 'a') ? 1 : 0;
                    if (cnt[i] != need) {
                        ok = false;
                        break;
                    }
                }
            }

            out.append(ok ? "YES" : "NO").append('\n');
        }

        System.out.print(out);
    }
}