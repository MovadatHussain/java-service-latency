# service-latency

Calculate nearest-rank p95 response time per service.

Rows contain service,latency_ms. Times are nonnegative whole milliseconds. Use plain comma-separated fields without embedded commas or header rows.

## Run

Requires a JDK 17 or newer. From the project directory:

```sh
java Main.java example.txt
```

Expected console output:

```text
api,90
web,10
```

To regression-test on Linux or macOS, run `java Main.java example.txt > actual.txt && diff -u expected.txt actual.txt`. The example and expected output are included for Windows users as well.
