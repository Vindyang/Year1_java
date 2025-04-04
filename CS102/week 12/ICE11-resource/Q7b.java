
public class Q7b {
    public static List<DVD> getDVDWithGenre(DVD[] dvdArray, String genre) {
        return null;
    }

    public static void main(String[] args) {
        int num = 1;
        // Test Case 1: Regular case with a valid genre
        {
            DVD[] dvdArray = {
                    new DVD("Movie A", 2020, "Action", 15.99),
                    new DVD("Movie B", 2021, "Comedy", 10.99),
                    new DVD("Movie C", 2022, "Action", 20.99)
            };
            String genre = "Action";
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: [Movie A, Movie C]%n");
            System.out.printf("Actual  : %s%n%n", getDVDWithGenre(dvdArray, genre).stream()
                    .map(DVD::getTitle).collect(Collectors.toList()));
        }
        // Test Case 2: Null array parameter
        {
            DVD[] dvdArray = null;
            String genre = "Action";
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: []%n");
            System.out.printf("Actual  : %s%n%n", getDVDWithGenre(dvdArray, genre));
        }
        // Test Case 3: Null genre parameter
        {
            DVD[] dvdArray = {
                    new DVD("Movie A", 2020, "Action", 15.99),
                    new DVD("Movie B", 2021, "Comedy", 10.99)
            };
            String genre = null;
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: []%n");
            System.out.printf("Actual  : %s%n%n", getDVDWithGenre(dvdArray, genre));
        }
        // Test Case 4: Genre not found in the array
        {
            DVD[] dvdArray = {
                    new DVD("Movie A", 2020, "Action", 15.99),
                    new DVD("Movie B", 2021, "Comedy", 10.99)
            };
            String genre = "Drama";
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: []%n");
            System.out.printf("Actual  : %s%n%n", getDVDWithGenre(dvdArray, genre));
        }
        // Test Case 5: Case-insensitive genre search
        {
            DVD[] dvdArray = {
                    new DVD("Movie A", 2020, "Action", 15.99),
                    new DVD("Movie B", 2021, "Comedy", 10.99),
                    new DVD("Movie C", 2022, "action", 20.99) // Different case
            };
            String genre = "action";
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: [Movie A, Movie C]%n");
            System.out.printf("Actual  : %s%n%n",
                    getDVDWithGenre(dvdArray, genre).stream()
                            .map(DVD::getTitle)
                            .collect(Collectors.toList()));
        }
        // Test Case 6: Empty array
        {
            DVD[] dvdArray = {};
            String genre = "Action";
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: []%n");
            System.out.printf("Actual  : %s%n%n", getDVDWithGenre(dvdArray, genre));
        }

        // Test Case 7: All DVDs match the genre
        {
            DVD[] dvdArray = {
                    new DVD("Movie A", 2020, "Action", 15.99),
                    new DVD("Movie B", 2021, "Action", 12.99),
                    new DVD("Movie C", 2022, "Action", 20.99)
            };
            String genre = "Action";
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: [Movie A, Movie B, Movie C]%n");
            System.out.printf("Actual  : %s%n%n",
                    getDVDWithGenre(dvdArray, genre).stream()
                            .map(DVD::getTitle)
                            .collect(Collectors.toList()));
        }

        // Test Case 8: Multiple genres with some matches
        {
            DVD[] dvdArray = {
                    new DVD("Movie A", 2020, "Action", 15.99),
                    new DVD("Movie B", 2021, "Comedy", 10.99),
                    new DVD("Movie C", 2022, "Action", 20.99),
                    new DVD("Movie D", 2023, "Drama", 8.99)
            };
            String genre = "Comedy";
            System.out.printf("Test %d%n", num++);
            System.out.printf("Expected: [Movie B]%n");
            System.out.printf("Actual  : %s%n%n",
                    getDVDWithGenre(dvdArray, genre).stream()
                            .map(DVD::getTitle)
                            .collect(Collectors.toList()));
        }
    }

}
