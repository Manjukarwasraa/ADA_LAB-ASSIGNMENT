import java.util.*;

class Item {
    int weight, value;
    double ratio;

    Item(int w, int v) {
        weight = w;
        value = v;
        ratio = (double)v / w;
    }
}

public class FractionalKnapsack {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        Item items[] = new Item[n];

        System.out.println("Enter value and weight:");
        for(int i = 0; i < n; i++) {
            int v = sc.nextInt();
            int w = sc.nextInt();
            items[i] = new Item(w, v);
        }

        System.out.print("Enter capacity: ");
        int W = sc.nextInt();

        // Sort by ratio (value/weight) descending
        Arrays.sort(items, (a, b) -> Double.compare(b.ratio, a.ratio));

        double totalProfit = 0;
        double fraction[] = new double[n];

        for(int i = 0; i < n; i++) {
            if(W >= items[i].weight) {
                W -= items[i].weight;
                totalProfit += items[i].value;
                fraction[i] = 1; // full item
            } else {
                fraction[i] = (double)W / items[i].weight;
                totalProfit += items[i].value * fraction[i];
                break;
            }
        }

        System.out.println("Maximum Profit: " + totalProfit);

        System.out.println("Fraction Vector:");
        for(int i = 0; i < n; i++) {
            System.out.print(fraction[i] + " ");
        }

        sc.close();
    }
}