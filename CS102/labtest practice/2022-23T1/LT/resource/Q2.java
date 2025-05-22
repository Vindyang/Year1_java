/**
 * Name :
 * Email:
 */

import labtest.*;
import java.util.*;

public class Q2 {
    public static List<Employee> getCommonAttendees(Meeting meeting1, Meeting meeting2) {
        List<Employee> result = new ArrayList<>();

        List<Employee> attendee1 = Arrays.asList(meeting1.getAttendees());
        List<Employee> attendee2 = Arrays.asList(meeting2.getAttendees());

        for (Employee attendee11 : attendee1) {
                for (Employee attendee22 : attendee2) {
                        if (attendee11.getName().equals(attendee22.getName())) {
                                result.add(attendee11);
                                break;
                        }
                }
        }
        // for (Employee emp : attendee1) {
        //         System.out.println(emp.getName());
        //         String emp1 = emp.getName();
        //         for (int i = 0; i < attendee1.size(); i++) {
        //                 if ( )
        //         }
        // }

        return result;
    }

    public static void main(String[] args) {
        int tcNum = 1;
        {
            List<Employee> result = getCommonAttendees(
                    new Meeting(
                            "M4",
                            new TimeSlot("12/12/2022 12:00", "12/12/2022 13:00"),
                            new Employee[]{
                                    new Employee("durian"),
                                    new Employee("apple"),
                                    new Employee("orange"),
                                    new Employee("pear")}),
                    new Meeting(
                            "M6",
                            new TimeSlot("13/12/2022 12:00", "13/12/2022 13:00"),
                            new Employee[]{
                                    new Employee("kiwi"),
                                    new Employee("banana"),
                                    new Employee("apple"),
                                    new Employee("coconut")
                            }
                    ));
            System.out.printf("Test %d%n", tcNum++);
            System.out.println("Expected:[apple]");
            System.out.println("Actual  :" + result);
            System.out.println();
        }
        {
            List<Employee> result = getCommonAttendees(
                    new Meeting(
                            "M1",
                            new TimeSlot("12/12/2022 12:00", "12/12/2022 13:00"),
                            new Employee[]{
                                    new Employee("persimmon"),
                                    new Employee("apple"),
                                    new Employee("durian"),
                                    new Employee("pear")
                            }),
                    new Meeting(
                            "M2",
                            new TimeSlot("13/12/2022 12:00", "13/12/2022 13:00"),
                            new Employee[]{
                                    new Employee("durian"),
                                    new Employee("pear"),
                                    new Employee("apple"),
                                    new Employee("durian")
                            }
                    ));
            System.out.printf("Test %d%n", tcNum++);
            System.out.println("Expected:[apple, durian, pear]");
            System.out.println("Actual  :" + result);
            System.out.println();
        }
        {
            List<Employee> result = getCommonAttendees(
                    new Meeting(
                            "M1",
                            new TimeSlot("12/12/2022 12:00", "12/12/2022 13:00"),
                            new Employee[]{
                                    new Employee("persimmon"),
                                    new Employee("durian"),
                                    new Employee("apple"),
                                    new Employee("pear")
                            }),
                    new Meeting(
                            "M2",
                            new TimeSlot("13/12/2022 12:00", "13/12/2022 13:00"),
                            new Employee[]{
                                    new Employee("guava"),
                                    new Employee("papaya"),
                                    new Employee("date"),
                                    new Employee("mango")
                            }
                    ));
            System.out.printf("Test %d%n", tcNum++);
            System.out.println("Expected:[]");
            System.out.println("Actual  :" + result);
            System.out.println();
        }

    }
}