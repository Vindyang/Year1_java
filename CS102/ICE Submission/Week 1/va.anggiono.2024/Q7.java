public class Q7 {
    public static void main(String[] args) {
  
        String[] days = {
                "On the first day of Christmas, my true love sent to me\n", 
                "A partridge in a pear tree.", 
                "Two turtle doves", 
                "Three French hens", 
                "Four calling birds", 
                "Five golden rings", 
                "Six geese a-laying", 
                "Seven swans a-swimming", 
                "Eight maids a-milking", 
                "Nine ladies dancing", 
                "Ten lords a-leaping", 
                "Eleven pipers piping", 
                "Twelve drummers drumming"
            
        };

        int index = 0; // Choose which day to display
        String firstDay = days[0];
        String first = "first";

        switch ( index ) {
            case 0:{
                System.out.print(days[0]);
                System.out.println(days[1]);
                System.out.println(); // Add a blank line for spacing
            }
            case 1:{
                //initialize second
                String second = "second";

                //replace first with second
                String SecondDay = firstDay.replace(first, second);

                System.out.print(SecondDay);
                System.out.println(days[2]);
                System.out.println("And " + days[1].toLowerCase());
                System.out.println(); // Add a blank line for spacing
            }
            case 2:{
                //initialize third
                String third = "third";

                //replace first with third
                String ThirdDay = firstDay.replace(first, third);

                System.out.print(ThirdDay);
                System.out.println(days[3] + ", " + days[2].toLowerCase());
                System.out.println("And " + days[1].toLowerCase());
                System.out.println(); // Add a blank line for spacing
            }
            case 3:{
                //initialize fourth
                String fourth = "fourth";

                //replace first with fourth
                String FourthDay = firstDay.replace(first, fourth);

                System.out.print(FourthDay);
                System.out.println(days[4] + ", " + days[3].toLowerCase() + ", " + days[2].toLowerCase());
                System.out.println("And " + days[1].toLowerCase());
                System.out.println(); // Add a blank line for spacing
            }
            case 4:{
                //initialize fifth
                String fifth = "fifth";

                //replace first with fifth
                String FifthDay = firstDay.replace(first, fifth);

                System.out.print(FifthDay);
                System.out.println(days[5] + ",");
                System.out.println(days[4] + ", " + days[3].toLowerCase() + ", " + days[2].toLowerCase());
                System.out.println("And " + days[1].toLowerCase());
                System.out.println(); // Add a blank line for spacing
            }
            case 5:{
                //initialize sixth
                String sixth = "sixth";

                //replace first with sixth
                String SixthDay = firstDay.replace(first, sixth);

                System.out.print(SixthDay);
                System.out.println(days[6] + ",");
                System.out.println(days[5] + ",");
                System.out.println(days[4] + ", " + days[3].toLowerCase() + ", " + days[2].toLowerCase());
                System.out.println("And " + days[1].toLowerCase());
                System.out.println(); // Add a blank line for spacing
            }
            case 6:{
                //initialize seventh
                String seventh = "seventh";

                //replace first with seventh
                String SeventhDay = firstDay.replace(first, seventh);

                System.out.print(SeventhDay);
                System.out.println(days[7] + ", " + days[6].toLowerCase() + ",");
                System.out.println(days[5] + ",");
                System.out.println(days[4] + ", " + days[3].toLowerCase() + ", " + days[2].toLowerCase());
                System.out.println("And " + days[1].toLowerCase());
                System.out.println(); // Add a blank line for spacing
            }
            case 7:{
                //initialize eighth
                String eighth = "eighth";

                //replace first with eighth
                String EighthDay = firstDay.replace(first, eighth);

                System.out.print(EighthDay);
                System.out.println(days[8] + "," + days[7].toLowerCase() + ", " + days[6].toLowerCase() + ",");
                System.out.println(days[5] + ",");
                System.out.println(days[4] + ", " + days[3].toLowerCase() + ", " + days[2].toLowerCase());
                System.out.println("And " + days[1].toLowerCase());
                System.out.println(); // Add a blank line for spacing
            }
            case 8:{
                //initialize ninth
                String ninth = "ninth";

                //replace first with ninth
                String NinthDay = firstDay.replace(first, ninth);

                System.out.print(NinthDay);
                System.out.println(days[9] + ", " + days[8].toLowerCase() + ", " + days[7].toLowerCase() + ", " + days[6].toLowerCase() + ",");
                System.out.println(days[5] + ",");
                System.out.println(days[4] + ", " + days[3].toLowerCase() + ", " + days[2].toLowerCase());
                System.out.println("And " + days[1].toLowerCase());
                System.out.println(); // Add a blank line for spacing
            }
            case 9:{
                //initialize tenth
                String tenth = "tenth";

                //replace first with tenth
                String TenthDay = firstDay.replace(first, tenth);

                System.out.print(TenthDay);
                System.out.println(days[10] + ", " + days[9].toLowerCase() + ", " + days[8].toLowerCase() + ", " + days[7].toLowerCase() + ", " + days[6].toLowerCase() + ",");
                System.out.println(days[5] + ",");
                System.out.println(days[4] + ", " + days[3].toLowerCase() + ", " + days[2].toLowerCase());
                System.out.println("And " + days[1].toLowerCase());
                System.out.println(); // Add a blank line for spacing
            }
            case 10:{
                //initialize eleventh
                String eleventh = "eleventh";

                //replace first with eleventh
                String EleventhDay = firstDay.replace(first, eleventh);

                System.out.print(EleventhDay);
                System.out.println(days[11] + ", " + days[10].toLowerCase() + ", " + days[9].toLowerCase() + ", " + days[8].toLowerCase() + ", " + days[7].toLowerCase() + ", ");
                System.out.println(days[6] + ",");
                System.out.println(days[5] + ",");
                System.out.println(days[4] + ", " + days[3].toLowerCase() + ", " + days[2].toLowerCase());
                System.out.println("And " + days[1].toLowerCase());
                System.out.println(); // Add a blank line for spacing
            }
            case 11:{
                //initialize twelfth
                String twelfth = "twelfth";

                //replace first with twelfth
                String TwelfthDay = firstDay.replace(first, twelfth);

                System.out.print(TwelfthDay);
                System.out.println(days[12] + ", " + days[11].toLowerCase() + ", " + days[10].toLowerCase() + ", " + days[9].toLowerCase() + ", " + days[8].toLowerCase() + ", " + days[7].toLowerCase() + ", " + days[6].toLowerCase() + ",");
                System.out.println(days[5] + ",");
                System.out.println(days[4] + ", " + days[3].toLowerCase() + ", " + days[2].toLowerCase());
                System.out.println("And " + days[1].toLowerCase());
                System.out.println(); // Add a blank line for spacing
            }
        }
    }
}