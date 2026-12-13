import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class SerialChecker {

    static class Op {
        int tx;
        int time;
        boolean isWrite;
        String item;

        Op(int tx, int time, boolean isWrite, String item) {
            this.tx = tx;
            this.time = time;
            this.isWrite = isWrite;
            this.item = item;
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        List<Op> ops = new ArrayList<>();
        int txCount = 0;

        String line;
        while ((line = in.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;
            if (line.equalsIgnoreCase("T")) {
                txCount++;
                continue;
            }
            String[] parts = line.split(",");
            int time = Integer.parseInt(parts[0].trim());
            String op = parts[1].trim().toUpperCase();
            String item = op.substring(op.indexOf('(') + 1, op.indexOf(')')).trim();
            boolean isWrite = op.startsWith("W");
            ops.add(new Op(txCount - 1, time, isWrite, item));
        }

        boolean[][] edge = new boolean[txCount][txCount];
        for (Op a : ops) {
            for (Op b : ops) {
                if (a.tx != b.tx
                        && a.time < b.time
                        && a.item.equals(b.item)
                        && (a.isWrite || b.isWrite)) {
                    edge[a.tx][b.tx] = true;
                }
            }
        }

        System.out.print(hasCycle(edge) ? "0" : "1");
    }

    static boolean hasCycle(boolean[][] edge) {
        int[] state = new int[edge.length];
        for (int i = 0; i < edge.length; i++) {
            if (state[i] == 0 && dfs(i, edge, state)) return true;
        }
        return false;
    }

    static boolean dfs(int u, boolean[][] edge, int[] state) {
        state[u] = 1;
        for (int v = 0; v < edge.length; v++) {
            if (!edge[u][v]) continue;
            if (state[v] == 1) return true;
            if (state[v] == 0 && dfs(v, edge, state)) return true;
        }
        state[u] = 2;
        return false;
    }
}