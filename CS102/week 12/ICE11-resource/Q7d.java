
public class Q7d {
    public static String[] getDVDTitlesInYear(DVD[] dvdArray, int year) {
        return null;
    }

    public static void main(String[] args) {
        int num = 1;
        // Test Case 1: DVDs in the specified year
        {
            DVD[] dvdArray = {
                    new DVD("Movie A", 2020, "Action", 15.99),
                    new DVD("Movie B", 2021, "Comedy", 12.99),
                    new DVD("Movie C", 2020, "Drama", 19.99),
                    new DVD("Movie D", 2021, "Action", 25.99)
            };
            int year = 2020;
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: [Movie A, Movie C]%n");
            System.out.printf("Actual  : %s%n%n", Arrays.toString(getDVDTitlesInYear(dvdArray, year)));
        }

        // Test Case 2: Null dvdArray parameter
        {
            DVD[] dvdArray = null;
            int year = 2020;
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: []%n");
            System.out.printf("Actual  : %s%n%n", Arrays.toString(getDVDTitlesInYear(dvdArray, year)));
        }

        // Test Case 3: No DVDs in the specified year
        {
            DVD[] dvdArray = {
                    new DVD("Movie A", 2020, "Action", 15.99),
                    new DVD("Movie B", 2021, "Comedy", 12.99),
                    new DVD("Movie C", 2022, "Drama", 19.99)
            };
            int year = 2023;
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: []%n");
            System.out.printf("Actual  : %s%n%n", Arrays.toString(getDVDTitlesInYear(dvdArray, year)));
        }

        // Test Case 4: All DVDs are from the specified year
        {
            DVD[] dvdArray = {
                    new DVD("Movie A", 2021, "Action", 15.99),
                    new DVD("Movie B", 2021, "Comedy", 12.99),
                    new DVD("Movie C", 2021, "Drama", 19.99)
            };
            int year = 2021;
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: [Movie A, Movie B, Movie C]%n");
            System.out.printf("Actual  : %s%n%n", Arrays.toString(getDVDTitlesInYear(dvdArray, year)));
        }

        // Test Case 5: Empty dvdArray
        {
            DVD[] dvdArray = {};
            int year = 2020;
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: []%n");
            System.out.printf("Actual  : %s%n%n", Arrays.toString(getDVDTitlesInYear(dvdArray, year)));
        }

        // Test Case 6: Single DVD in the array that matches the specified year
        {
            DVD[] dvdArray = {
                    new DVD("Movie A", 2020, "Action", 15.99)
            };
            int year = 2020;
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: [Movie A]%n");
            System.out.printf("Actual  : %s%n%n", Arrays.toString(getDVDTitlesInYear(dvdArray, year)));
        }

        // Test Case 7: DVDs with years that are different than the specified year
        {
            DVD[] dvdArray = {
                    new DVD("Movie A", 2020, "Action", 15.99),
                    new DVD("Movie B", 2021, "Comedy", 12.99),
                    new DVD("Movie C", 2022, "Drama", 19.99)
            };
            int year = 2023;
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: []%n");
            System.out.printf("Actual  : %s%n%n", Arrays.toString(getDVDTitlesInYear(dvdArray, year)));
        }
    }

}
