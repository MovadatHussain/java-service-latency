import java.nio.file.*;
import java.math.*;
import java.time.*;
import java.util.*;

class Main {
    static String[] fields(String row, int count) {
        String[] values = row.split(",", -1);
        if (values.length != count) throw new IllegalArgumentException("unexpected column count: " + row);
        for (int i = 0; i < values.length; i++) {
            values[i] = values[i].strip();
            if (values[i].isEmpty()) throw new IllegalArgumentException("empty field: " + row);
        }
        return values;
    }

    public static void main(String[] args) throws Exception {
        if (args.length != 1) throw new IllegalArgumentException("usage: java Main.java input.txt");
        var rows = Files.readAllLines(Path.of(args[0]));
        var samples = new TreeMap<String, List<Long>>();
        for (String row : rows) {
            var f = fields(row, 2);
            long ms = Long.parseLong(f[1]);
            if (ms < 0) throw new IllegalArgumentException("latency must be nonnegative");
            samples.computeIfAbsent(f[0], k -> new ArrayList<>()).add(ms);
        }
        samples.forEach((service, values) -> {
            Collections.sort(values);
            int rank = (int)Math.ceil(values.size() * 0.95);
            System.out.println(service + "," + values.get(rank - 1));
        });
    }
}
