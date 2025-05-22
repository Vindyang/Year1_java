♣public class StarPatterns {
    public static void main(String[] args) {
        int n = 5; // Size of the pattern

        // 1. Right-Angled Triangle (Left-Aligned)
        /*
        *
        **
        ***
        ****
        *****
        */
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        
        System.out.println();

        // 2. Right-Angled Triangle (Right-Aligned)
        /*
            *
           **
          ***
         ****
        *****
        */
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println();
        
        // 3. Inverted Right-Angled Triangle (Left-Aligned)
        /*
        *****
        ****
        ***
        **
        *
        */
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println();
        
        // 4. Inverted Right-Angled Triangle (Right-Aligned)
        /*
        *****
         ****
          ***
           **
            *
        */
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println();
        
        // 5. Pyramid
        /*
            *
           ***
          *****
         *******
        *********
        */
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println();
        
        // 6. Inverted Pyramid
        /*
        *********
         *******
          *****
           ***
            *
        */
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        
        System.out.println();
        
        // 7. Diamond Shape
        /*
            *
           ***
          *****
         *******
        *********
         *******
          *****
           ***
            *
        */
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = n - 1; i >= 1; i--) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
