public class CaloriesCalculatorTest {
    public static void main(String[] args) {

        CaloriesCalculator calculator = new CaloriesCalculator();

        NewYearGoodie tart = new NewYearGoodie("Pineapple Tarts", 82.5, 20);
        NewYearGoodie bakkwa = new NewYearGoodie("Bak Kwa", 115, 28);
        NewYearGoodie loveLetters = new NewYearGoodie("Love Letter", 56.5, 13);

        //check which goodie is more sinful
        boolean isMoreSinful = tart.isMoreSinful(bakkwa);
        System.out.println(tart.getName() + " more sinful than " + bakkwa.getName() + ": " + isMoreSinful);
        
        //return the calories per gram of the goodie
        System.out.printf(tart.getName() + " (calories per gram) : %.2f\n", tart.getCaloriesPerGram());
        System.out.printf(bakkwa.getName() + " (calories per gram) : %.2f\n", bakkwa.getCaloriesPerGram());
        System.out.printf(loveLetters.getName() + " (calories per gram) : %.2f\n", loveLetters.getCaloriesPerGram());

        //total calories
        calculator.addNewYearGoodie(tart, 2);
        calculator.addNewYearGoodie(bakkwa, 3);
        calculator.addNewYearGoodie(loveLetters, 5);
        System.out.println("Total Calories : " + calculator.getTotalCalories());

        NewYearGoodie sinful = calculator.getMostSinfulGoodie();
        System.out.println("Most sinful goodie : " + sinful.getName());
    }
}
