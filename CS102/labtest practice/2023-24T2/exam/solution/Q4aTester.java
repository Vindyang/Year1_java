import java.util.*;

public class Q4aTester {
    public static int computeScore(char[][] expected, char[][] actual) {
        if (expected.length != actual.length) {
            return 0;
        }
        for (int i = 0; i < expected.length; i++) {
            if (expected[i].length != actual[i].length) {
                return 0;
            }
        }
        int count = 0;
        for (int i = 0; i < expected.length; i++) {
            if (Arrays.compare(expected[i], actual[i]) == 0) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        { // TC1
            int score = 0;
            int total = 0;
            try {
                char[][] block = { { 'X', 'X', 'X' } };
                char[][] expected = { { 'X' }, { 'X' }, { 'X' } };
                char[][] actual = Q4a.rotate(block);
                total = expected.length;
                score = computeScore(expected, actual);
            } catch (Throwable e) {

            }
            // if (score == 0) {
            //     System.out.print(",0");
            // } else {
                System.out.print("," + (score == total ? "0.8" : "0"));
            // }
        }
        { // TC2
            int score = 0;
            int total = 0;
            try {
                char[][] block = {
                        { 'X', 'E', 'E', 'E', 'E' },
                        { 'X', 'X', 'X', 'E', 'X' }
                };
                char[][] expected = {
                        { 'X', 'X' },
                        { 'X', 'E' },
                        { 'X', 'E' },
                        { 'E', 'E' },
                        { 'X', 'E' }

                };
                char[][] actual = Q4a.rotate(block);
                total = expected.length;
                score = computeScore(expected, actual);
            } catch (Throwable e) {

            }
            // if (score == 0) {
            //     System.out.print(",0");
            // } else {
                System.out.print("," + (score == total ? "0.7" : "0"));
            // }      
        }
        { // TC3
            int score = 0;
            int total = 0;
            try {
                char[][] block = {
                        { 'X', 'X', 'X', 'E' },
                        { 'X', 'E', 'E', 'E' }
                };
                char[][] expected = { { 'X', 'X' }, { 'E', 'X' }, { 'E', 'X' }, { 'E', 'E' } };
                char[][] actual = Q4a.rotate(block);
                total = expected.length;
                score = computeScore(expected, actual);
            } catch (Throwable e) {

            }
            // if (score == 0) {
            //     System.out.print(",0");
            // } else {
                System.out.print("," + (score == total ? "0.7" : "0"));
            // }      
         }
        { // TC4
            int score = 0;
            int total = 0;
            try {
                char[][] block = {
                        { 'X', 'X', 'E', 'X' },
                        { 'X', 'X', 'X', 'E' }
                };
                char[][] expected = { { 'X', 'X' }, { 'X', 'X' }, { 'X', 'E' }, { 'E', 'X' } };
                char[][] actual = Q4a.rotate(block);
                total = expected.length;
                score = computeScore(expected, actual);
            } catch (Throwable e) {

            }
            // if (score == 0) {
            //     System.out.print(",0");
            // } else {
                System.out.print("," + (score == total ? "0.7" : "0"));
            // }
        }
        { // TC5
            int total = 0;
            int score = 0;
            try {
                char[][] block = {
                        { 'X', 'X', 'E', 'X' },
                        { 'X', 'X', 'X', 'E' } };
                char[][] expected = { { 'E', 'X', 'X', 'X' },
                        { 'X', 'E', 'X', 'X' } };

                char[][] actual = Q4a.rotate(Q4a.rotate(block));
                total = expected.length;
                score = computeScore(expected, actual);
            } catch (Throwable e) {

            }
            // if (score == 0) {
            //     System.out.print(",0");
            // } else {
                System.out.print("," + (score == total ? "0.7" : "0"));
            // }
        }
        { // TC6
            int total = 0;
            int score = 0;
            try {
                char[][] block = {
                        { 'X', 'X', 'E', 'X' },
                        { 'X', 'X', 'X', 'E' } };
                char[][] expected = {
                        { 'X', 'E' },
                        { 'E', 'X' },
                        { 'X', 'X' },
                        { 'X', 'X' }
                };

                char[][] actual = Q4a.rotate(Q4a.rotate(Q4a.rotate(block)));
                // for (int i = 0; i < actual.length; i++) {
                //     System.out.println(Arrays.toString(actual[i]));
                // }
                total = expected.length;
                score = computeScore(expected, actual);
            } catch (Throwable e) {

            }
            // if (score == 0) {
            //     System.out.print(",0");
            // } else {
                System.out.print("," + (score == total ? "0.7" : "0"));
            // }
        }
        { // TC7
            int total = 0;
            int score = 0;
            try {
                char[][] block = {
                        { 'X', 'X', 'E', 'X' },
                        { 'X', 'X', 'X', 'E' } };
                char[][] expected = {
                    { 'X', 'X', 'E', 'X' },
                    { 'X', 'X', 'X', 'E' } };

                char[][] actual = Q4a.rotate(Q4a.rotate(Q4a.rotate(Q4a.rotate(block))));
                // for (int i = 0; i < actual.length; i++) {
                //     System.out.println(Arrays.toString(actual[i]));
                // }
                total = expected.length;
                score = computeScore(expected, actual);
            } catch (Throwable e) {

            }
            // if (score == 0) {
            //     System.out.print(",0");
            // } else {
                System.out.print("," + (score == total ? "0.7" : "0"));
            // }
        }
    }
}