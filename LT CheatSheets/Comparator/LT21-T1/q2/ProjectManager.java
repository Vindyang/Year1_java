import java.util.*;


public class ProjectManager extends Employee{

    private ArrayList<Project> projects;

    public ProjectManager(String name, String yyyyMM){
        super(name, yyyyMM);
        this.projects = new ArrayList<Project>();
    }

    public ProjectManager(String name, String yyyyMM, double salary){
        super(name, yyyyMM, salary);
        this.projects = new ArrayList<Project>();
    }

    public ProjectManager(String name, String yyyyMM, ArrayList<Project> projects){
        super(name, yyyyMM);
        this.projects = projects;
    }

    public void addProject(Project proj){
        this.projects.add(proj);
    }

    public ArrayList<Project> getProjects() {
        return this.projects;
    }

    public void removeProject(Project proj){
        this.projects.remove(proj);
    }

    public int getProjectWorth(){
        int total = 0;
        for(Project project : this.projects){
            total += project.getWorth();
        }
        return total;
    }

    public double getBonus(){
        double total = 0;
        for(Project project : this.projects){
            if(project.isCompleted()){
                total += project.getWorth();
            }
        }

        return 0.01 * total;
    }

    public boolean equals(Object obj){
        if(obj instanceof ProjectManager){
            ProjectManager another = (ProjectManager)obj;

            if(super.equals(another) && this.projects.size() == another.projects.size()){
                Collections.sort(this.projects);
                Collections.sort(another.projects);
                for(int i = 0; i < this.projects.size(); i++){
                    if(!(this.projects.get(i).equals(another.projects.get(i)))){
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public String toString(){
        return String.format("[Name : %s, type: Project Manager, JoinedDate %s, projects worth %d]", super.getName(), super.getJoinYearMonth(), this.getProjectWorth());
    }
}

