public class TimeComparison {
    public static boolean hasConflict(List<LocalTime[]> meetings, LocalTime newStart, LocalTime newEnd) {
        for (LocalTime[] m : meetings) {
            LocalTime existingStart = m[0];
            LocalTime existingEnd = m[1];
    
            // If start1 < end2 && start2 < end1 → overlap
            if (newStart.isBefore(existingEnd) && existingStart.isBefore(newEnd)) {
                return true;
            }
        }
        return false;
    }
    
    public static List<LocalTime[]> getFreeTimes(List<LocalTime[]> meetings, LocalTime dayStart, LocalTime dayEnd) {
        List<LocalTime[]> free = new ArrayList<>();
    
        // Sort by start time
        meetings.sort(Comparator.comparing(m -> m[0]));
    
        LocalTime current = dayStart;
    
        for (LocalTime[] m : meetings) {
            LocalTime mStart = m[0];
            LocalTime mEnd = m[1];
    
            if (current.isBefore(mStart)) {
                free.add(new LocalTime[]{current, mStart});
            }
    
            if (current.isBefore(mEnd)) {
                current = mEnd;
            }
        }
    
        if (current.isBefore(dayEnd)) {
            free.add(new LocalTime[]{current, dayEnd});
        }
    
        return free;
    }
    
}
