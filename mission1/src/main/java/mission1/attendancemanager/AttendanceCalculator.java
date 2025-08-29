package mission1.attendancemanager;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static mission1.attendancemanager.Attendant.*;

public class AttendanceCalculator {
    static final int WEEKDAY_POINT = 1;
    static final int WEEKEND_POINT = 2;
    static final int TRAINING_POINT = 3;
    static final int BONUS_POINT = 10;
    static final int CNT_FOR_BONUS = 10;
    static final int POINTS_FOR_GOLD = 50;
    static final int POINTS_FOR_SILVER = 30;

    Map<CountType, Integer> pointByCountType = new ConcurrentHashMap<>();

    private static AttendanceCalculator attendanceCalculator;

    private AttendanceCalculator() {
        setCalculation();
    }

    public static AttendanceCalculator getInstance() {
        if(attendanceCalculator == null)
            attendanceCalculator = new AttendanceCalculator();
        return attendanceCalculator;
    }

    void setCalculation() {
        for(CountType c : CountType.values()) {
            pointByCountType.put(c, WEEKDAY_POINT);
        }
        pointByCountType.put(CountType.WEDNESDAY, TRAINING_POINT);
        pointByCountType.put(CountType.SATURDAY, WEEKEND_POINT);
        pointByCountType.put(CountType.SUNDAY, WEEKEND_POINT);
    }

    void updateAttendanceData(Attendant attendant) {
        Map<CountType, Integer> attendanceCount = attendant.getAttendanceCount();
        int totalPoints = getTotalPoints(attendanceCount);
        Grade grade = getGradeByTotalPoints(totalPoints);
        boolean isRemoved = isAttendantToBeRemoved(attendanceCount);

        attendant.setAttendanceData(totalPoints, grade, isRemoved);
    }

    int getTotalPoints(Map<CountType, Integer> attendanceCount) {
        int total = 0;

        for(CountType countType : CountType.values()) {
            int cnt = attendanceCount.get(countType);
            int point = pointByCountType.get(countType);

            total += cnt * point;
        }

        if(attendanceCount.get(CountType.WEDNESDAY) >= CNT_FOR_BONUS) {
            total += BONUS_POINT;
        }
        if(attendanceCount.get(CountType.SATURDAY) + attendanceCount.get(CountType.SUNDAY) >= CNT_FOR_BONUS) {
            total += BONUS_POINT;
        }

        return total;
    }

    Grade getGradeByTotalPoints(int totalPoints) {
        Grade grade;
        if (totalPoints >= POINTS_FOR_GOLD) {
            grade = Grade.GOLD;
        } else if (totalPoints >= POINTS_FOR_SILVER) {
            grade = Grade.SILVER;
        } else {
            grade = Grade.NORMAL;
        }
        return grade;
    }

    boolean isAttendantToBeRemoved(Map<CountType, Integer> attendanceCount) {
        int cnt = 0;
        cnt += attendanceCount.get(CountType.WEDNESDAY);
        cnt += attendanceCount.get(CountType.SATURDAY);
        cnt += attendanceCount.get(CountType.SUNDAY);
        return cnt <= 0;
    }
}
