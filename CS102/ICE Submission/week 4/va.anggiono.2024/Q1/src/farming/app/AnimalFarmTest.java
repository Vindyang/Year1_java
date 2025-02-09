/**
 * Created by yeowleong on 4/5/16.
 */
/*STEP 1: add in the package statement
        2: add in the import statement
        3: organize them into directories
        4: write your javac command
        5: write your java command
*/
package farming.app;

//starting point
import farming.*;

public class AnimalFarmTest {
    public static void main(String[] args) {
        AnimalFarm farm = new AnimalFarm();
        farm.makeNoise();
    }
}
