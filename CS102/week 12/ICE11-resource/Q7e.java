
public class Q7e {
    public static List<DVD> getUniqueDVDs(DVD[] dvdArray1, DVD[] dvdArray2) {
        return null;
    }

    public static void main(String[] args) {
        int num = 1;
        // Test Case 1: Both arrays have unique DVDs
        {
            DVD[] dvdArray1 = {
                    new DVD("Movie A", 2020, "Action", 15.99),
                    new DVD("Movie B", 2021, "Comedy", 12.99)
            };
            DVD[] dvdArray2 = {
                    new DVD("Movie C", 2022, "Drama", 19.99),
                    new DVD("Movie D", 2023, "Horror", 9.99)
            };
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: [Movie A, Movie B, Movie C, Movie D]%n");
            System.out.printf("Actual  : %s%n%n", getUniqueDVDs(dvdArray1, dvdArray2)
                    .stream()
                    .map(DVD::getTitle)
                    .toList());
        }
        // Test Case 2: One array is null
        {
            DVD[] dvdArray1 = {
                    new DVD("Movie A", 2020, "Action", 15.99),
                    new DVD("Movie B", 2021, "Comedy", 12.99)
            };
            DVD[] dvdArray2 = null;
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: [Movie A, Movie B]%n");
            System.out.printf("Actual  : %s%n%n", getUniqueDVDs(dvdArray1, dvdArray2)
                    .stream()
                    .map(DVD::getTitle)
                    .toList());
        }
        // Test Case 3: Both arrays are null
        {
            DVD[] dvdArray1 = null;
            DVD[] dvdArray2 = null;
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: null%n");
            System.out.printf("Actual  : %s%n%n", (getUniqueDVDs(dvdArray1, dvdArray2)==null)?
                null:getUniqueDVDs(dvdArray1, dvdArray2)
                    .stream()
                    .map(DVD::getTitle)
                    .toList());
        }
        // Test Case 4: One array is empty
        {
            DVD[] dvdArray1 = {};
            DVD[] dvdArray2 = {
                    new DVD("Movie C", 2022, "Drama", 19.99),
                    new DVD("Movie D", 2023, "Horror", 9.99)
            };
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: [Movie C, Movie D]%n");
            System.out.printf("Actual  : %s%n%n", getUniqueDVDs(dvdArray1, dvdArray2)
                    .stream()
                    .map(DVD::getTitle)
                    .toList());
        }
        // Test Case 5: Both arrays are empty
        {
            DVD[] dvdArray1 = {};
            DVD[] dvdArray2 = {};
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: []%n");
            System.out.printf("Actual  : %s%n%n", getUniqueDVDs(dvdArray1, dvdArray2)
                    .stream()
                    .map(DVD::getTitle)
                    .toList());
        }
        // Test Case 6: Both arrays contain some duplicate DVDs
        {
            DVD[] dvdArray1 = {
                    new DVD("Movie A", 2020, "Action", 15.99),
                    new DVD("Movie B", 2021, "Comedy", 12.99)
            };
            DVD[] dvdArray2 = {
                    new DVD("Movie B", 2021, "Comedy", 12.99),
                    new DVD("Movie C", 2022, "Drama", 19.99)
            };
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: [Movie A, Movie C]%n");
            System.out.printf("Actual  : %s%n%n", getUniqueDVDs(dvdArray1, dvdArray2)
                    .stream()
                    .map(DVD::getTitle)
                    .toList());
        }
        // Test Case 7: Both arrays contain completely identical DVDs
        {
            DVD[] dvdArray1 = {
                    new DVD("Movie A", 2020, "Action", 15.99),
                    new DVD("Movie B", 2021, "Comedy", 12.99)
            };
            DVD[] dvdArray2 = {
                    new DVD("Movie C", 2022, "Action", 16.99),
                    new DVD("Movie D", 2023, "Comedy", 17.99)
            };
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: [Movie A, Movie B, Movie C, Movie D]%n");
            System.out.printf("Actual  : %s%n%n", getUniqueDVDs(dvdArray1, dvdArray2)
                    .stream()
                    .map(DVD::getTitle)
                    .toList());
        }

    }

}
