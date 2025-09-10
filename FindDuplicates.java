
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

public class FindDuplicates {

    public static List<Integer> findDuplicatesNestedLoops(List<Integer> l) {
        // replace "return null" with your code:

        List<Integer> returnList = new ArrayList<>();

        int k = 0;
        for (int i = 0; i < l.size(); i++) {
            for (int j = i + 1; j < l.size(); j++) {
                if (i != j) {
                    if (Objects.equals(l.get(i), l.get(j))) {
                        if (!returnList.contains(l.get(i))) {
                            returnList.add(k, l.get(i));
                            k++;
                        }
                    }
                }

            }

        }

        return returnList;
    }


    public static List<Integer> check(List<Integer> myList) {
        HashSet<Integer> sh = new HashSet<>();
        List<Integer> dups = new ArrayList<>();
        for (int i = 0; i < myList.size(); i++) {
            if (!sh.add(myList.get(i)) && !dups.contains(myList.get(i))) {
                dups.add(myList.get(i));
            }
        }

        return dups;
    }

    public static void main(String[] args) {
        // some test strings:
        List<Integer> sample1 = new ArrayList<>(Arrays.asList(3, 7, 5, 6, 7, 4, 8, 5, 7, 66));
        List<Integer> sample2 = new ArrayList<>(Arrays.asList(3, 5, 6, 4, 4, 5, 66, 6, 7, 6));
        List<Integer> sample3 = new ArrayList<>(Arrays.asList(3, 0, 5, 1, 0));
        List<Integer> sample4 = new ArrayList<>(Arrays.asList(3));
        System.out.println("Sample 1: " + findDuplicatesNestedLoops(sample1));
        System.out.println("Sample 2: " + findDuplicatesNestedLoops(sample2));
        System.out.println("Sample 3: " + findDuplicatesNestedLoops(sample3));
        System.out.println("Sample 4: " + findDuplicatesNestedLoops(sample4));
        System.out.println("Sample 1: " + check(sample1));
        System.out.println("Sample 2: " + check(sample2));
        System.out.println("Sample 3: " + check(sample3));
        System.out.println("Sample 4: " + check(sample4));
    }

}
