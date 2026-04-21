import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/** Randil Henry
 20240649 */

public class GraphParser {
    //Reads an input file containing pairs of numbers and builds a graph.
    public static DirectedGraph loadGraphFromFile(String filename) {
        DirectedGraph parsedGraph = new DirectedGraph();

        try (Scanner fileScanner = new Scanner(new File(filename))) {

            // Skip the first line
            if (fileScanner.hasNextLine()) fileScanner.nextLine();

            // Loop through the file as long as there are numbers to read
            while (fileScanner.hasNextInt()) {
                int sourceVertex = fileScanner.nextInt();

                // Ensure there is a matching destination vertex for the pair
                if (fileScanner.hasNextInt()) {
                    int destinationVertex = fileScanner.nextInt();
                    parsedGraph.addEdge(sourceVertex, destinationVertex);
                } else {
                    System.err.println("Incomplete edge pair at the end of the file.");
                }
            }

        } catch (FileNotFoundException e) {
            System.err.println("File not found");
        }

        return parsedGraph;
    }
}
