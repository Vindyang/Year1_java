import java.util.*;
import java.util.stream.*;
import java.io.*;
public class LambdaCompareBy {
    Collections.sort(scheduled, new Comparator<Meeting>() {
        @Override
        public int compare(Meeting m1, Meeting m2) {
            return m1.getSlot().getStart().compareTo(m2.getSlot().getStart());
        }
    });
// is the same as
    Collections.sort(scheduled , Comparator.comparing(a -> a.getSlot().getStart()));    
}
