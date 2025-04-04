

public class Q7a {
    public static DVD getMostExpensiveDVD(DVD[] dvdArray) {
        return null;
    }

    public static void main(String[] args) {
        int num = 1;

        // Test Case 1: Regular case with multiple DVDs
        {
            DVD[] dvdArray = {
                    new DVD("Movie A", 2020, "Action", 19.99),
                    new DVD("Movie B", 2021, "Comedy", 25.99),
                    new DVD("Movie C", 2022, "Action", 30.99),
                    new DVD("Movie D", 2022, "Action", 20.99)
            }; // Manually created array of DVDs

            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: Movie C%n"); // Movie C is the most expensive
            System.out.printf("Actual  : %s%n%n", getMostExpensiveDVD(dvdArray).getTitle());
        }

        // Test Case 2: Empty DVD array
        {
            DVD[] dvdArray = new DVD[0]; // Empty array
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: null%n"); // Expecting null since there are no DVDs in the array
            System.out.printf("Actual  : %s%n%n", getMostExpensiveDVD(dvdArray) == null ? "null"
                    : getMostExpensiveDVD(dvdArray).getTitle());
        }

        // Test Case 3: Null array
        {
            DVD[] dvdArray = null; // Null input
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: null%n"); // Expecting null since the array is null
            System.out.printf("Actual  : %s%n%n", getMostExpensiveDVD(dvdArray) == null ? "null"
                    : getMostExpensiveDVD(dvdArray).getTitle());
        }

        // Test Case 4: Single DVD in the array
        {
            DVD[] dvdArray = { new DVD("Movie A", 2020, "Action", 19.99) }; // Single DVD
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: Movie A%n"); // Only one DVD, it should be the most expensive
            System.out.printf("Actual  : %s%n%n", getMostExpensiveDVD(dvdArray).getTitle());
        }

        // Test Case 5: All DVDs with the same price
        // it will return the first one
        {
            DVD[] dvdArray = {
                    new DVD("Movie A", 2020, "Action", 19.99),
                    new DVD("Movie B", 2021, "Comedy", 19.99),
                    new DVD("Movie C", 2022, "Action", 19.99)
            };
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: Movie A%n"); // Any DVD can be the "most expensive" as they all
                                                      // have the same price
            System.out.printf("Actual  : %s%n%n", getMostExpensiveDVD(dvdArray).getTitle());
        }

        // Test Case 6: DVDs with prices in descending order
        {
            DVD[] dvdArray = {
                    new DVD("Movie A", 2020, "Action", 19.99),
                    new DVD("Movie B", 2021, "Comedy", 25.99),
                    new DVD("Movie C", 2022, "Action", 30.99)
            }; // Prices in descending order
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: Movie C%n"); // Movie C is the most expensive
            System.out.printf("Actual  : %s%n%n", getMostExpensiveDVD(dvdArray).getTitle());
        }

        // Test Case 7: DVDs with prices in ascending order
        {
            DVD[] dvdArray = {
                    new DVD("Movie A", 2020, "Action", 9.99),
                    new DVD("Movie B", 2021, "Comedy", 15.99),
                    new DVD("Movie C", 2022, "Action", 30.99)
            }; // Prices in ascending order
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: Movie C%n"); // Movie C is the most expensive
            System.out.printf("Actual  : %s%n%n", getMostExpensiveDVD(dvdArray).getTitle());
        }

        // Test Case 8: DVDs with identical prices but different years
        // it will return the first
        {
            DVD[] dvdArray = {
                    new DVD("Movie A", 2020, "Action", 25.99),
                    new DVD("Movie B", 2021, "Comedy", 25.99),
                    new DVD("Movie C", 2022, "Action", 25.99)
            };
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: Movie A%n");
            System.out.printf("Actual  : %s%n%n", getMostExpensiveDVD(dvdArray).getTitle());
        }

        // Test Case 9: DVDs with different genres and prices
        {
            DVD[] dvdArray = {
                    new DVD("Movie A", 2020, "Action", 9.99),
                    new DVD("Movie B", 2021, "Comedy", 15.99),
                    new DVD("Movie C", 2022, "Action", 30.99),
                    new DVD("Movie D", 2022, "Drama", 19.99)
            }; // Multiple genres and prices
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: Movie C%n"); // Movie C is the most expensive
            System.out.printf("Actual  : %s%n%n", getMostExpensiveDVD(dvdArray).getTitle());
        }

        // Test Case 10: All DVDs have the same price and year
        {
            DVD[] dvdArray = {
                    new DVD("Movie A", 2022, "Action", 30.99),
                    new DVD("Movie B", 2022, "Comedy", 30.99),
                    new DVD("Movie C", 2022, "Action", 30.99)
            }; // All DVDs have the same price and year
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: Movie A%n"); // Any DVD can be the "most expensive" as they all
                                                      // have the same price
            System.out.printf("Actual  : %s%n%n", getMostExpensiveDVD(dvdArray).getTitle());
        }
    }

}
