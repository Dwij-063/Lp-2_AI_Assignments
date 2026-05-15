import java.util.*;

// Job class
class Job 
{
    int id, deadline, profit;

    Job(int id, int deadline, int profit) 
    {
        this.id = id;
        this.deadline = deadline;
        this.profit = profit;
    }
}

// Main class
class JobScheduling 
{

    public static void main(String[] args) 
    {

        // Creating job objects
        Job[] jobs = 
        {
            new Job(1, 2, 100),
            new Job(2, 1, 50),
            new Job(3, 2, 10)
        };

        // Sort jobs according to profit in descending order
        Arrays.sort(jobs, (a, b) -> b.profit - a.profit);

        // Slot array to store scheduled jobs
        int[] slot = new int[3];

        // Initialize all slots as empty
        Arrays.fill(slot, -1);

        int totalProfit = 0;

        // Perform job scheduling
        for (Job j : jobs) 
        {

            // Check available slot before deadline
            for (int i = j.deadline - 1; i >= 0; i--) 
            {

                if (slot[i] == -1) 
                {
                    slot[i] = j.id;
                    totalProfit += j.profit;
                    break;
                }
            }
        }

        // Print scheduled jobs
        System.out.println("Scheduled Jobs:");

        for (int i = 0; i < slot.length; i++) 
        {
            if (slot[i] != -1) 
            {
                System.out.println("Slot " + (i + 1) + " -> Job " + slot[i]);
            }
        }

        // Print maximum profit
        System.out.println("Maximum Profit: " + totalProfit);
    }
}