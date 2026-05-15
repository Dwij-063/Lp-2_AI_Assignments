import java.util.*;

class Assign1_DFS 
{

    private Map<String, List<String>> graph = new HashMap<>();

    // Add connection (undirected)
    public void addConnection(String b1, String b2) 
    {
        graph.putIfAbsent(b1, new ArrayList<>());
        graph.putIfAbsent(b2, new ArrayList<>());

        graph.get(b1).add(b2);
        graph.get(b2).add(b1);
    }

    // DFS using Stack
    public void dfs(String start) 
    {
        Set<String> visited = new HashSet<>();
        Stack<String> stack = new Stack<>();

        stack.push(start);

        while (!stack.isEmpty()) 
        {
            String book = stack.pop();

            if (!visited.contains(book)) 
            {
                System.out.println("Reading Book: " + book);
                visited.add(book);

                // Push neighbors
                for (String neighbor : graph.get(book)) 
                {
                    if (!visited.contains(neighbor)) 
                    {
                        stack.push(neighbor);
                    }
                }
            }
        }
    }

    public static void main(String[] args) 
    {
        Assign1_DFS  app = new Assign1_DFS();

        app.addConnection("Java Basics", "OOP Concepts");
        app.addConnection("Java Basics", "Data Structures");
        app.addConnection("OOP Concepts", "Design Patterns");
        app.addConnection("Data Structures", "Algorithms");
        app.addConnection("Algorithms", "AI Basics");

        System.out.println("DFS using Stack (Book Reading):");
        app.dfs("Java Basics");
    }
}