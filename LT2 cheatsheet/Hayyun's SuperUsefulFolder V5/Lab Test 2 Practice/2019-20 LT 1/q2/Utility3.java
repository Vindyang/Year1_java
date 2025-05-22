import java.util.*;

public class Utility3 {

    public static void removeDisqualifiedSMUXSections(List<Course> courses) {
        List<Course> result = new ArrayList<>();

        for (Course course : courses) {
            Iterator<Section> it = course.iterator();
            Course temp = new Course(course.getName());
            while (it.hasNext()) {
                Section section = it.next();
                if (section instanceof SMUXSection) {
                    SMUXSection smux = (SMUXSection) section;
                    if (smux.getSponsor() != null) {
                        temp.addSection(smux);
                    }
                } else {
                    temp.addSection(section);
                }
            }
            result.add(temp);
        }


        for(int i = 0; i < result.size(); i++){
            courses.set(i, result.get(i));
        }
        

    }

    public static void main(String[] args) {
        Course c1 = new Course("Fishing");
        c1.addSection(new SMUXSection("G1"));
        c1.addSection(new SMUXSection("G2", new Sponsor("Ah Beng")));

        Course c2 = new Course("Gardening");
        c2.addSection(new SMUXSection("G1"));
        c2.addSection(new SMUXSection("G2", new Sponsor("Ah Beng")));

        Course c3 = new Course("Sewing");
        c3.addSection(new Section("G1"));
        c3.addSection(new SMUXSection("G2", new Sponsor("Ah Beng")));

        List<Course> courses = new ArrayList<>();
        courses.add(c1);
        courses.add(c2);
        courses.add(c3);

        System.out.println("Test");
        System.out.println("Before:" + courses);
        removeDisqualifiedSMUXSections(courses);
        System.out.println("After ... ");
        System.out.println("Expected:[Fishing[G2], Gardening[G2], Sewing[G1, G2]]");
        System.out.println("Actual  :" + courses);
    }
}
