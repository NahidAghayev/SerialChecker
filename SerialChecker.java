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
    }
}