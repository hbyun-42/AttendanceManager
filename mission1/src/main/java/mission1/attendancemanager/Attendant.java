package mission1.attendancemanager;


import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Attendant {
    private String name;
    private Map<CountType, Integer> attendanceCount = new ConcurrentHashMap<>();
    private int points;
    private Grade grade;
    private boolean isRemoved;

    Attendant(String name) {
        this.name = name;
        for(CountType c : CountType.values()) {
            attendanceCount.put(c, 0);
        }
        points = 0;
        grade = Grade.NORMAL;
        isRemoved = false;
    }

    public Map<CountType, Integer> getAttendanceCount() {
        return attendanceCount;
    }

    public String getName() {
        return name;
    }

    public int getPoints() {
        return points;
    }

    public Grade getGrade() {
        return grade;
    }

    public boolean isRemoved() {
        return isRemoved;
    }

    public void setAttendanceData(int totalPoints, Grade grade, boolean isRemoved) {
        this.points = totalPoints;
        this.grade = grade;
        this.isRemoved = isRemoved;
    }

    void increaseAttendance(String typename) throws IllegalArgumentException {
        CountType type = CountType.valueOf(typename.toUpperCase());
        attendanceCount.replace(type, attendanceCount.get(type) + 1);
    }

    public enum CountType {
        MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
    }

    public enum Grade {
        GOLD, SILVER, NORMAL
    }
}
