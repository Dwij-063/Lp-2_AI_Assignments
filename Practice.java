
import java.util.*;
public class Practice 
{
    private HashMap<String,List<String>> graph = new HashMap<>();

public void addConnections(String b1,String b2)
{
graph.putIfAbsent(b1,new ArrayList<>());
graph.putIfAbsent(b2,new ArrayList<>());

graph.get(b1).add(b2);
graph.get(b2).add(b1);
}


public void dfs(String start)
{

Set<String> visited = new HashSet<>();
Stack<String> stack = new Stack<>();

stack.push(start);

while(!stack.isEmpty())
{
String book = stack.pop();

if(!visited.contains(book))
{
System.out.println("Reading book : "+book);
visited.add(book);

for(String neigh : graph.get(book))
{
if(!visited.contains(neigh))
{
stack.push(neigh);
}
}
}
}
}


public static void main(String args[])
{
Practice p = new Practice();
p.addConnections("Chap 1","section 1");
p.addConnections("Chap 1","section 2");
p.addConnections("section 1","section 1.1");
p.addConnections("section 1.1","section 1.1.1");
p.addConnections("section 1.1.1","section 1.1.1.1");
p.addConnections("section 2","section 2.1");
p.addConnections("section 2","section 2.2");
    
p.dfs("Chap 1");
}


    
}
