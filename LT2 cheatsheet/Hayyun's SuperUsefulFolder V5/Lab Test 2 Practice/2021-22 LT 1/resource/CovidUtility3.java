import java.util.*;

public class CovidUtility3 {
        public static Employee[] getViolators(List<Employee> employees, List<Entry> entries){
                if(entries == null || entries.size() == 0){
                        return null;
                }

                List<Employee> list = new ArrayList<>();
                Map<String, Employee> neeMap = new HashMap<>();

                for(Employee employee : employees){
                        if(employee instanceof NonEssentialEmployee){
                                NonEssentialEmployee neEmployee = (NonEssentialEmployee) employee;
                                neeMap.put(employee.getEmployeeId(), neEmployee.getDaysOfWeek());
                        }
                }

                //System.out.println(neeMap);
                
                for(Entry entry : entries){
                        if(neeMap.containsKey(entry.getEmployeeId())){
                                //List<Integer> tempList = Arrays.asList(neeMap.get(entry.getEmployeeId()));

                                boolean found = false;
                                for(int num : neeMap.get(entry.getEmployeeId())){
                                        if(num == entry.getStartDateTime().getDayOfWeek()){
                                                found = true;
                                                break;
                                        }
                                }

                                if(!found){
                                        list.add(entry.);
                                }

                                // System.out.println(Arrays.toString(neeMap.get(entry.getEmployeeId())));
                                // System.out.println(entry.getStartDateTime().getDayOfWeek());
                        }
                }


                Employee[] result = list.toArray(new Employee[0]);

                return result;
        }

        public static void main(String[] args) {
                {

                        List<Employee> employees = List.of(
                                        new Employee("apple"),
                                        new NonEssentialEmployee("papaya", new int[] { 5 }),
                                        new NonEssentialEmployee("pear", null),
                                        new NonEssentialEmployee("orange", new int[] { 1, 3, 2 }));

                        List<Entry> entries = List.of(
                                        new Entry("pear",
                                                        new SimpleDateTime(2021, 11, 4, 10, 0),
                                                        new SimpleDateTime(2021, 11, 4, 10, 1)),
                                        new Entry("papaya",
                                                        new SimpleDateTime(2021, 11, 5, 10, 0),
                                                        new SimpleDateTime(2021, 11, 5, 11, 0)),
                                        new Entry("papaya",
                                                        new SimpleDateTime(2021, 11, 12, 10, 0),
                                                        new SimpleDateTime(2021, 11, 12, 11, 0)),
                                        new Entry("orange",
                                                        new SimpleDateTime(2021, 11, 1, 10, 0),
                                                        new SimpleDateTime(2021, 11, 1, 11, 0)),
                                        new Entry("orange",
                                                        new SimpleDateTime(2021, 11, 2, 10, 0),
                                                        new SimpleDateTime(2021, 11, 2, 11, 0)),
                                        new Entry("orange",
                                                        new SimpleDateTime(2021, 11, 3, 10, 0),
                                                        new SimpleDateTime(2021, 11, 3, 11, 0)));
                        System.out.println("Test 1");
                        System.out.println("Expected:[pear]");
                        System.out.println("Actual  :" + Arrays.toString(getViolators(employees, entries)));
                        System.out.println();
                }

                // {

                // List<Employee> employees = List.of(
                // new Employee("apple"));

                // List<Entry> entries = List.of(
                // new Entry("apple",
                // new SimpleDateTime(2021, 11, 5, 10, 0),
                // new SimpleDateTime(2021, 11, 5, 11, 0)
                // ),
                // new Entry("apple",
                // new SimpleDateTime(2021, 11, 6, 10, 0),
                // new SimpleDateTime(2021, 11, 6, 11, 0)
                // ),
                // new Entry("apple",
                // new SimpleDateTime(2021, 11, 7, 10, 0),
                // new SimpleDateTime(2021, 11, 7, 11, 0)
                // ),
                // new Entry("apple",
                // new SimpleDateTime(2021, 11, 1, 10, 0),
                // new SimpleDateTime(2021, 11, 1, 11, 0)
                // ),
                // new Entry("apple",
                // new SimpleDateTime(2021, 11, 4, 10, 0),
                // new SimpleDateTime(2021, 11, 4, 11, 0)
                // ),
                // new Entry("apple",
                // new SimpleDateTime(2021, 11, 3, 10, 0),
                // new SimpleDateTime(2021, 11, 3, 11, 0)
                // ),
                // new Entry("apple",
                // new SimpleDateTime(2021, 11, 2, 10, 0),
                // new SimpleDateTime(2021, 11, 2, 11, 0)
                // )
                // );
                // System.out.println("Test 2");
                // System.out.println("Expected:[]");
                // System.out.println("Actual :" + Arrays.toString(getViolators(employees,
                // entries)));
                // System.out.println();
                // }

                // {

                // List<Employee> employees = List.of(
                // new NonEssentialEmployee("apple", new int[]{5}),
                // new NonEssentialEmployee("berry", new int[]{3, 5}),
                // new NonEssentialEmployee("carrot", new int[]{1, 3, 2}));

                // List<Entry> entries = List.of(
                // new Entry("apple",
                // new SimpleDateTime(2021, 11, 4, 10, 0),
                // new SimpleDateTime(2021, 11, 4, 10, 1)
                // ),
                // new Entry("berry",
                // new SimpleDateTime(2021, 11, 4, 10, 0),
                // new SimpleDateTime(2021, 11, 4, 11, 0)
                // ),
                // new Entry("carrot",
                // new SimpleDateTime(2021, 11, 4, 10, 0),
                // new SimpleDateTime(2021, 11, 4, 11, 0)
                // )
                // );
                // System.out.println("Test 3");
                // System.out.println("Expected:[apple, berry, carrot]");
                // System.out.println("Actual :" + Arrays.toString(getViolators(employees,
                // entries)));
                // System.out.println();
                // }
        }
}
