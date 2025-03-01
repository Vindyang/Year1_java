import java.util.Comparator;

import java.util.*;

public class EmployeeComparator implements Comparator<Employee>{
    public int compare(Employee o1, Employee o2){
        if(o1 instanceof Administrator && o2 instanceof ProjectManager){
            return 1;
        } 
        if(o1 instanceof ProjectManager && o2 instanceof Administrator){
            return -1;
        }

        if(o1 instanceof ProjectManager && o2 instanceof ProjectManager){
            ProjectManager o1PM = (ProjectManager) o1;
            ProjectManager o2PM = (ProjectManager) o2;
            return Integer.compare(o2PM.getProjectWorth(), o1PM.getProjectWorth());
        }

        if(o1.getName().compareTo(o2.getName()) != 0){
            return o1.getName().compareTo(o2.getName());
        }

        return o1.getJoinYearMonth().compareTo(o2.getJoinYearMonth());

    }
}
