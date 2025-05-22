import java.util.Comparator;
// Note
// compare(a, b)
// if return 1 → a goes **after** b
// if return -1 → a goes **before** b

public class ModuleUtility2 implements Comparator<Module> {

    @Override
    public int compare(Module m1, Module m2) {
        int m1TypePosition = moduleTypePosition(m1);
        int m2TypePosition = moduleTypePosition(m2);
        if (m1TypePosition != m2TypePosition) {
            return Integer.compare(m1TypePosition, m2TypePosition);
        }

        LessonTime m1LessonStart = m1.getLessonStart();
        LessonTime m2LessonStart = m2.getLessonStart();
        if (m1LessonStart.until(m2LessonStart) > 0) {
            return -1;
        } else if (m1LessonStart.until(m2LessonStart) < 0) {
            return 1;
        }

        LessonTime m1LessonEnd = m1.getLessonEnd();
        LessonTime m2LessonEnd = m2.getLessonEnd();
        if (m1LessonEnd.until(m2LessonEnd) < 0) {
            return -1;
        } else if (m1LessonEnd.until(m2LessonEnd) > 0) {
            return 1;
        }

        String[] m1CodeParts = splitCode(m1.getCode());
        String[] m2CodeParts = splitCode(m2.getCode());

        int subjectAreaCmp = m1CodeParts[0].compareTo(m2CodeParts[0]);
        if (subjectAreaCmp != 0) {
            return subjectAreaCmp;
        }

        return Integer.parseInt(m1CodeParts[1]) - Integer.parseInt(m2CodeParts[1]);
    }

    private int moduleTypePosition(Module module) {
        return switch (module) {
            case ProgrammeCoreModule programmeCoreModule -> 0;
            case FacultyCoreModule facultyCoreModule -> 1;
            case CoreModule coreModule -> 2;
            case ElectiveModule electiveModule -> 3;
            case ArchivedModule archivedModule -> 5;
            default -> 4;
        };
    }

    private String[] splitCode(String code) {
        String[] parts = new String[2];

        int i = 0;
        while (i < code.length() && !Character.isDigit(code.charAt(i))) {
            i++;
        }
        parts[0] = code.substring(0, i);
        parts[1] = code.substring(i);

        return parts;
    }
}
