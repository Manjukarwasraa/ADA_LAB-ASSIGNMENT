import java.util.*;

class Activity {
    int start, finish;

    Activity(int s, int f) {
        start = s;
        finish = f;
    }
}

public class ActivitySelection {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of activities: ");
        int n = sc.nextInt();

        Activity arr[] = new Activity[n];

        System.out.println("Enter start and finish times:");
        for(int i = 0; i < n; i++) {
            int s = sc.nextInt();
            int f = sc.nextInt();
            arr[i] = new Activity(s, f);
        }

        // Sort by finish time
        Arrays.sort(arr, (a, b) -> a.finish - b.finish);

        System.out.println("Selected Activities:");

        int count = 1;
        int lastFinish = arr[0].finish;

        System.out.println("(" + arr[0].start + "," + arr[0].finish + ")");

        for(int i = 1; i < n; i++) {
            if(arr[i].start >= lastFinish) {
                System.out.println("(" + arr[i].start + "," + arr[i].finish + ")");
                lastFinish = arr[i].finish;
                count++;
            }
        }

        System.out.println("Maximum Activities: " + count);

        sc.close();
    }
}
