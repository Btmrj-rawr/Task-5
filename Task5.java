import java.util.*;

public class Task5 {
    public static void main(String[] args) {
        int n1 = 1;
        int n2 = 24;
        int n3 = 27;

        ArrayList<Integer> list = new ArrayList<>();
        list.add(n1);
        list.add(n2);
        list.add(n3);

        if (n1 == n2 && n2 == n3)
            System.out.println("All numbers are equal");
        else {
            int largest = Collections.max(list);
            System.out.println("The largest number is " + largest);
        }
    }
}