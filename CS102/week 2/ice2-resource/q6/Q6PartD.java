import java.util.Scanner;

public class Q6PartD {
    public static void main(String[] args) {
    
        /* Creates a community garden. */
        CommunityGarden garden = new CommunityGarden("Duke Garden");

        System.out.println();

        System.out.println("Part D: getPercentageOfLeasedPlotsWithCrop");
        System.out.println("Test 1: Passed in category V(vegetable)");
        System.out.println("Expected:50.0");
        System.out.println("Actual  :" + getPercentageOfLeasedPlotsWithCrop(garden, 'V'));
        System.out.println();
        System.out.println("Test 2: Passed in category F(flower)");
        System.out.println("Expected:33.333333333333336"); 
        System.out.println("Actual  :" + getPercentageOfLeasedPlotsWithCrop(garden, 'F'));
        System.out.println("Note: output may differ slightly due to floating point error.");
        System.out.println();
    }

   
    /*
     * garden     - the specified community garden, assumed not null.
     * category   - the crop's category (F, V or H)
     * (F - Flower, V - Vegetable , H - Herb)
     *
     * Returns the percentage of leased plots (i.e.
     * plots that has a farmer) with the specified category of crop planted
     * i.e.
     *     total leased plots with specified category of crop planted
     *     ------------------------------------------------------------
     *                         total leased plots
     *
     * If there is no leased plots, print 0.0.
     * */
    public static double getPercentageOfLeasedPlotsWithCrop(CommunityGarden garden, char category) {
        // insert your code here.
        int totalLeasedPlots = 0;
        int totalLeasedPlotsWithCategory = 0;

        //loop through all the plots in the garden
        for (int i = 1; i <= garden.getTotalPlots(); i++) {
            //this will get the plot based on the index of the loop
            Plot plot = garden.getPlot(i);  
            //this will check if the plot is available and if there is any farmer
            if (plot != null && plot.getFarmer() != null) {
                totalLeasedPlots++;
                
                //this will check if there is any crop at the plot and it will get the category of the crop
                if (plot.getCrop() != null && plot.getCrop().getCategory() == category) {
                    totalLeasedPlotsWithCategory++;
                }
            }
        }

        double percentage = (double) totalLeasedPlotsWithCategory / totalLeasedPlots * 100;

        return percentage;
       
    }
}