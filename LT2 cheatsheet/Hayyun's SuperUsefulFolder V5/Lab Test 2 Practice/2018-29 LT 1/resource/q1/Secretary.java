import java.util.*;

public class Secretary {
    private String name;
    private String school;
    private Staff boss;

    public Secretary(String name, String school, Staff boss) {
        this.name = name;
        this.school = school;
        this.boss = boss;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSchool() {
        return school;
    }

    public void setSchool(String school) {
        this.school = school;
    }

    public Staff getBoss() {
        return boss;
    }

    public void setBoss(Staff boss) {
        this.boss = boss;
    }

    public String toString() {
        return String.format("Secretary{name='%s', school='%s', boss='%s'}", this.name, this.school,
                this.boss.getName());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Secretary))
            return false;
        Secretary other = (Secretary) o;
        return Objects.equals(name, other.name) &&
                Objects.equals(school, other.school) &&
                Objects.equals(boss, other.boss);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, school, boss);
    }

}
