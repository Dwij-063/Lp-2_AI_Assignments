import java.util.*;

class Assign_AStar 
{

    static int[][] goal = {{1,2,3},{4,5,6},{7,8,0}};

    static class Node 
    {
        int[][] s;
        int h, g, f;
        Node(int[][] s, int g) 
        {
            this.s = s;
            this.g = g;
            this.h = h(s);
            this.f = g + this.h;
        }
    }

    // Manhattan Distance (short version)
    static int h(int[][] s) 
    {
        int d = 0;
        for(int i=0;i<3;i++)
            for(int j=0;j<3;j++)
            {
                int v = s[i][j];
                if(v!=0)
                {
                    int x = (v-1)/3, y = (v-1)%3;
                    d += Math.abs(i-x)+Math.abs(j-y);
                }
            }
        return d;
    }

    static void print(int[][] s)
    {
        for(int[] r:s)
        {
            for(int v:r) 
                System.out.print(v+" ");
            System.out.println();
        }
    }

    static int[][] copy(int[][] a)
    {
        int[][] b=new int[3][3];
        for(int i=0;i<3;i++)
            b[i]=a[i].clone();
        return b;
    }

    static List<Node> neighbors(Node n)
    {
        List<Node> list=new ArrayList<>();
        int x=0,y=0;

        for(int i=0;i<3;i++)
            for(int j=0;j<3;j++)
                if(n.s[i][j]==0)
                {
                    x=i;y=j;
                }

        int[][] d={{1,0},{-1,0},{0,1},{0,-1}};
        for(int[] k:d)
        {
            int nx=x+k[0], ny=y+k[1];
            if(nx>=0 && ny>=0 && nx<3 && ny<3)
            {
                int[][] ns=copy(n.s);
                ns[x][y]=ns[nx][ny];
                ns[nx][ny]=0;
                list.add(new Node(ns,n.g+1));
            }
        }
        return list;
    }

    static void aStar(int[][] start)
    {
        PriorityQueue<Node> pq=new PriorityQueue<>(Comparator.comparingInt(n->n.f));
        Set<String> vis=new HashSet<>();

        pq.add(new Node(start,0));

        while(!pq.isEmpty())
        {
            Node cur=pq.poll();

            System.out.println("\nState:");
            print(cur.s);
            System.out.println("g="+cur.g+" h="+cur.h+" f="+cur.f);

            if(Arrays.deepEquals(cur.s,goal))
            {
                System.out.println("Goal Reached!");
                return;
            }

            vis.add(Arrays.deepToString(cur.s));

            for(Node nb:neighbors(cur))
                if(!vis.contains(Arrays.deepToString(nb.s)))
                    pq.add(nb);
        }
    }

    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int[][] start=new int[3][3];

        System.out.println("Enter initial state:");
        for(int i=0;i<3;i++)
            for(int j=0;j<3;j++)
                start[i][j]=sc.nextInt();

        System.out.println("\nGoal State:");
        print(goal);

        aStar(start);
    }
}