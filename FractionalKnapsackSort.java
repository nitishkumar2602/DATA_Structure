import java.util.*;

class Tuple {
    float ratio;
    int weight;
    int profit;
    int id;

    Tuple(int id, float r, int w, int p) {
        this.id = id;
        this.ratio = r;
        this.weight = w;
        this.profit = p;
    }
}

public class FractionalKnapsackSort {

    static class RatioComparator implements Comparator<Tuple> {
        public int compare(Tuple a, Tuple b) {
            return Float.compare(b.ratio, a.ratio);
        }
    }

    public static void main(String[] args) {
        int[] weights = { 30, 70, 40, 50, 10 };
        int[] profits = { 150, 140, 120, 100, 90 };
        int n = weights.length; // #items
        float[] ratios = new float[n];
        int W = 150;

        for (int i = 0; i < n; i++) {
            ratios[i] = profits[i] / weights[i];
        }

        Tuple[] items = new Tuple[n];
        for (int i = 0; i < n; i++) {
            items[i] = new Tuple(i + 1, ratios[i], weights[i], profits[i]);
        }
        Arrays.sort(items, new RatioComparator()); // nlogn

        int current_weight = 0;
        int total_profit = 0;

        for (Tuple item : items) {
            if (item.weight <= (W - current_weight)) {
                total_profit += item.profit;
                current_weight += item.weight;
                System.out.println("Item-> " + item.id + " (" + item.weight + "," + item.profit + ")");
            } else {
                total_profit += item.ratio * (W - current_weight);
                System.out.println(
                        "Item-> " + item.id + " (" + (W - current_weight) + "," + item.ratio * (W - current_weight)
                                + ")");
                current_weight += (W - current_weight);
                break;
            }
        }
        System.out.println(total_profit);

    }
}