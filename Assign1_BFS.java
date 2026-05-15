import java.util.*;

class Assign1_BFS 
{

    private Map<String, List<String>> graph = new HashMap<>();

    // Add friendship (undirected)
    public void addFriendship(String p1, String p2) 
    {
        graph.putIfAbsent(p1, new ArrayList<>());
        graph.putIfAbsent(p2, new ArrayList<>());

        graph.get(p1).add(p2);
        graph.get(p2).add(p1);
    }

    // BFS using Queue
    public void bfs(String start) 
    {
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) 
        {
            String person = queue.poll();
            System.out.println("Visited: " + person);

            for (String friend : graph.get(person)) 
            {
                if (!visited.contains(friend)) 
                {
                    visited.add(friend);
                    queue.add(friend);
                }
            }

            
        }
    }

    public static void main(String[] args) 
    {
        Assign1_BFS network = new Assign1_BFS();

        network.addFriendship("Alice", "Bob");
        network.addFriendship("Alice", "Charlie");
        network.addFriendship("Bob", "David");
        network.addFriendship("Charlie", "Eve");
        network.addFriendship("David", "Frank");

        System.out.println("BFS using Queue (Friends of Friends):");
        network.bfs("Alice");
    }
}