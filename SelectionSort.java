import java.util.*;

class FoodItem 
{
    String name;
    int price;

    FoodItem(String name, int price) 
    {
        this.name = name;
        this.price = price;
    }
}

class SelectionSort 
{

    static void selectionSort(FoodItem[] items) 
    {
        int n = items.length;

        for (int i = 0; i < n - 1; i++) 
        {
            int minIndex = i;

            for (int j = i + 1; j < n; j++) 
            {
                if (items[j].price < items[minIndex].price) 
                {
                    minIndex = j;
                }
            }

            FoodItem temp = items[i];
            items[i] = items[minIndex];
            items[minIndex] = temp;
        }
    }

    static void display(FoodItem[] items) 
    {
        for (FoodItem item : items) 
        {
            System.out.println(item.name + " - ₹" + item.price);
        }
    }

    // 🔹 Safe integer input
    static int getInt(Scanner sc) {
        while (!sc.hasNextInt())
        {
            System.out.print("Invalid input! Enter a number: ");
            sc.next(); // discard wrong input
        }
        return sc.nextInt();
    }

    public static void main(String[] args) 
    {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of food items: ");
        int n = getInt(sc);   // ✅ safe input
        sc.nextLine();

        FoodItem[] items = new FoodItem[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter details for item " + (i + 1));

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Price: ");
            int price = getInt(sc);   // ✅ safe input
            sc.nextLine();

            items[i] = new FoodItem(name, price);
        }

        System.out.println("\nBefore Sorting:");
        display(items);

        selectionSort(items);

        System.out.println("\nAfter Sorting (Cheapest First):");
        display(items);
    }
}


