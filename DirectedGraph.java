import java.util.*;

/** Randil Henry
 20240649 */

public class DirectedGraph {

    private final Map<Integer, List<Integer>> outAdj; //stores the outgoing edges
    private final Map<Integer, List<Integer>> inAdj; //stores the incoming edges
    private final Map<Integer, Integer> outDegrees; //stores the number of outgoing edges for each vertex
    private final Queue<Integer> sinksQueue; //queue that stores current sinks for immediate retrieval

    public DirectedGraph() {
        this.outAdj = new HashMap<>();
        this.inAdj = new HashMap<>();
        this.outDegrees = new HashMap<>();
        this.sinksQueue = new LinkedList<>();
    }

    //ensures a vertex is tracked in the graph even if it has no edges
    // and it also updates only if the vertex does not exist.
    private void addVertex(int vertex){
        outAdj.putIfAbsent(vertex, new ArrayList<>());
        inAdj.putIfAbsent(vertex, new ArrayList<>());
        outDegrees.putIfAbsent(vertex, 0);
    }

    public void addEdge(int source, int destination){
        //ensure the source and destination exits in our graph
        addVertex(source);
        addVertex(destination);

        //add the edge to the adjacency lists
        outAdj.get(source).add(destination);
        inAdj.get(destination).add(source);

        //increment the out degree
        int currentOutDegree = outDegrees.get(source);
        outDegrees.put(source, currentOutDegree + 1);

    }

    //scans all vertices to find initial sinks (outDegrees = 0) and add them to the queue
    public void initialiseSinks() {
        for(Map.Entry<Integer, Integer> entry : outDegrees.entrySet()){
            if (entry.getValue() == 0){
                sinksQueue.add(entry.getKey());
            }
        }
    }

    //finds a sink removes it from the graph and updates the necessary connections
    public int removeNextSink(){
        if(sinksQueue.isEmpty()){
            return -1;
        }
        //find the first sink
        int currentSink = sinksQueue.poll();

        //find all vertices that point to this sink
        List<Integer> parents = inAdj.get(currentSink);
        if (parents != null){
            for (int parent : parents){
                //reduce the outDegree of the parent
                int updatedOutDegree = outDegrees.get(parent) - 1;
                outDegrees.put(parent, updatedOutDegree);
                //if parent is a sink update the queue
                if (updatedOutDegree == 0){
                    sinksQueue.add(parent);
                }
            }
        }
        //remove the vertex
        outAdj.remove(currentSink);
        inAdj.remove(currentSink);
        outDegrees.remove(currentSink);

        return currentSink;

    }
    //check if the graph is completely empty
    public boolean isEmpty(){
        return outDegrees.isEmpty();
    }
    //retrives the vertices that remain in the graph
    public Iterable<Integer> getRemainingVertices() {
        return outDegrees.keySet();
    }
    //gets the outgoing neighbors for a specific vertex
    public List<Integer> getNeighbors(int vertex) {
        return outAdj.getOrDefault(vertex, new ArrayList<>());
    }
}
