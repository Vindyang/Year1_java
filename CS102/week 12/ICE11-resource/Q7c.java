
public class Q7c {
    public static List<DVD> getDVDWithPriceBetween(DVD[] dvdArray, double minPrice, double maxPrice) {
        return null;
    }

    public static void main(String[] args) {
        int num = 1;
        // Test Case 1: Regular case with DVDs in the specified price range
        {
            DVD[] dvdArray = {
                    new DVD("Movie A", 2020, "Action", 15.99),
                    new DVD("Movie B", 2021, "Comedy", 10.99),
                    new DVD("Movie C", 2022, "Action", 20.99),
                    new DVD("Movie D", 2023, "Drama", 25.99)
            };
            double minPrice = 10;
            double maxPrice = 20;
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: [Movie A, Movie B]%n");
            System.out.printf("Actual  : %s%n%n", getDVDWithPriceBetween(dvdArray, minPrice, maxPrice).stream()
                    .map(DVD::getTitle).collect(Collectors.toList()));
        }

        // Test Case 2: Null array parameter
        {
            DVD[] dvdArray = null;
            double minPrice = 10;
            double maxPrice = 20;
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: []%n");
            System.out.printf("Actual  : %s%n%n", getDVDWithPriceBetween(dvdArray, minPrice, maxPrice));
        }

        // Test Case 3: No DVDs within the price range
        {
            DVD[] dvdArray = {
                    new DVD("Movie A", 2020, "Action", 25.99),
                    new DVD("Movie B", 2021, "Comedy", 22.99)
            };
            double minPrice = 10;
            double maxPrice = 20;
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: []%n");
            System.out.printf("Actual  : %s%n%n", getDVDWithPriceBetween(dvdArray, minPrice, maxPrice));
        }

        // Test Case 4: All DVDs within the price range
        {
            DVD[] dvdArray = {
                    new DVD("Movie A", 2020, "Action", 15.99),
                    new DVD("Movie B", 2021, "Comedy", 12.99),
                    new DVD("Movie C", 2022, "Action", 19.99)
            };
            double minPrice = 10;
            double maxPrice = 20;
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: [Movie A, Movie B, Movie C]%n");
            System.out.printf("Actual  : %s%n%n", 
                    getDVDWithPriceBetween(dvdArray, minPrice, maxPrice).stream()
                                                                        .map(DVD::getTitle)
                                                                        .collect(Collectors.toList()));
        }

        // Test Case 5: Price range with the minimum price greater than the maximum
        // price
        {
            DVD[] dvdArray = {
                    new DVD("Movie A", 2020, "Action", 15.99),
                    new DVD("Movie B", 2021, "Comedy", 12.99),
                    new DVD("Movie C", 2022, "Action", 19.99)
            };
            double minPrice = 20;
            double maxPrice = 10;
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: []%n");
            System.out.printf("Actual  : %s%n%n", getDVDWithPriceBetween(dvdArray, minPrice, maxPrice));
        }

        // Test Case 6: Empty array
        {
            DVD[] dvdArray = {};
            double minPrice = 10;
            double maxPrice = 20;
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: []%n");
            System.out.printf("Actual  : %s%n%n", getDVDWithPriceBetween(dvdArray, minPrice, maxPrice));
        }

        // Test Case 7: DVDs with prices exactly at the min and max price boundaries
        {
            DVD[] dvdArray = {
                    new DVD("Movie A", 2020, "Action", 10.00),
                    new DVD("Movie B", 2021, "Comedy", 20.00)
            };
            double minPrice = 10;
            double maxPrice = 20;
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: [Movie A, Movie B]%n");
            System.out.printf("Actual  : %s%n%n", getDVDWithPriceBetween(dvdArray, minPrice, maxPrice).stream()
                    .map(DVD::getTitle).collect(Collectors.toList()));
        }
        // Test Case 9: Single DVD in the array
        {
            DVD[] dvdArray = {
                    new DVD("Movie A", 2020, "Action", 15.99)
            };
            double minPrice = 10;
            double maxPrice = 20;
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: [Movie A]%n");
            System.out.printf("Actual  : %s%n%n", getDVDWithPriceBetween(dvdArray, minPrice, maxPrice).stream()
                    .map(DVD::getTitle).collect(Collectors.toList()));
        }

        // Test Case 10: Price range where all DVDs are excluded
        {
            DVD[] dvdArray = {
                    new DVD("Movie A", 2020, "Action", 25.99),
                    new DVD("Movie B", 2021, "Comedy", 30.99),
                    new DVD("Movie C", 2022, "Action", 35.99)
            };
            double minPrice = 10;
            double maxPrice = 20;
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: []%n");
            System.out.printf("Actual  : %s%n%n", getDVDWithPriceBetween(dvdArray, minPrice, maxPrice));
        }

    }

}
