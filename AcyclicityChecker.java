import java.io.RandomAccessFile;
import java.util.*;


/** Randil Henry
20240649 */
public class AcyclicityChecker {

    public static boolean checkGraph(DirectedGraph graph, boolean quiet) {
        List<Integer> eliminatedSinks = new ArrayList<>();

        //remove sinks until none are left
        int currentSink;
        while ((currentSink = graph.removeNextSink()) != -1) {
            eliminatedSinks.add(currentSink);
        }

        //if the graph is empty, it's acyclic
        if (graph.isEmpty()) {
            if (!quiet) {
                System.out.println("Result: Acyclic");
                System.out.println("Sinks eliminated in order: " + eliminatedSinks);
            }
            return true;
        }

        //graph is not empty but no sinks found, so it's cyclic
        if (!quiet) {
            System.out.println("Result: Cyclic");
            System.out.println("Sinks eliminated before getting stuck: " + eliminatedSinks);
            findAndPrintCycle(graph);
        }
        return false;
    }


    //finds and prints a cycle from the remaining vertices.
    private static void findAndPrintCycle(DirectedGraph graph) {
        //pick any remaining vertex to start tracing
        int startNode = graph.getRemainingVertices().iterator().next();

        List<Integer> path = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();

        int current = startNode;
        while (!visited.contains(current)) {
            path.add(current);
            visited.add(current);

            //move to the first available neighbor (there must be at least one, otherwise it would be a sink)
            List<Integer> neighbors = graph.getNeighbors(current);
            if (neighbors.isEmpty()) break; // Should never happen in a cyclic remnant
            current = neighbors.get(0);
        }

        // The path now contains a cycle, but might have a "tail". Extract just the loop.
        int cycleStartIndex = path.indexOf(current);
        List<Integer> cycle = path.subList(cycleStartIndex, path.size());

        System.out.print("Cycle found: ");
        for (int node : cycle) {
            System.out.print(node + " -> ");
        }
        System.out.println(current); // Close the loop visually
    }
}