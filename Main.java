import java.io.File;

/** Randil Henry
 20240649 */

public class Main {
    public static void main(String[] args) {
        // 1. Run a small test first to satisfy Task 6b (two small benchmarks) [cite: 60]
        System.out.println("--- SMALL BENCHMARK DEMO ---");
        runSingleTest("benchmarks/acyclic/a_40_0.txt", false);
        System.out.println("----------------------------\n");
        runSingleTest("benchmarks/cyclic/c_40_0.txt", false);
        System.out.println("============================\n");

        // 2. Run the large doubling hypothesis benchmark (Task 6c)
        System.out.println("--- PERFORMANCE BENCHMARK ---");
        int[] sizes = {40, 80, 160, 320, 640, 1280, 2560, 5120, 10240};

        System.out.println("Testing Acyclic Files:");
        runBatch("benchmarks/acyclic/a_", sizes);

        System.out.println("\nTesting Cyclic Files:");
        runBatch("benchmarks/cyclic/c_", sizes);
    }

    private static void runSingleTest(String filepath, boolean quiet) {
        File f = new File(filepath);
        if (!f.exists()) return;

        DirectedGraph graph = GraphParser.loadGraphFromFile(filepath);
        graph.initialiseSinks();
        AcyclicityChecker.checkGraph(graph, quiet);
    }

    private static void runBatch(String prefix, int[] sizes) {
        for (int size : sizes) {
            long totalTime = 0;
            int successfulRuns = 0;

            for (int run = 0; run < 5; run++) {
                String filename = prefix + size + "_" + run + ".txt";
                File f = new File(filename);
                if (!f.exists()) continue;

                DirectedGraph graph = GraphParser.loadGraphFromFile(filename);
                graph.initialiseSinks();

                // Start timer
                long startTime = System.nanoTime();

                // Run algorithm quietly (so printing doesn't slow down the benchmark)
                AcyclicityChecker.checkGraph(graph, true);

                // End timer
                long endTime = System.nanoTime();
                totalTime += (endTime - startTime);
                successfulRuns++;
            }

            if (successfulRuns > 0) {
                long avgTimeMs = (totalTime / successfulRuns) / 1_000_000;
                System.out.printf("Size %-6d : Average Time = %d ms%n", size, avgTimeMs);
            }
        }
    }
}