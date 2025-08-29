package mission2.attendancemanager;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static mission2.attendancemanager.Attendant.*;
import static mission2.attendancemanager.AttendanceCalculator.*;
import static org.junit.jupiter.api.Assertions.*;

class AttendanceCalculatorTest {
    AttendanceCalculator attendanceCalculator;

    @BeforeEach
    void setUp() {
        attendanceCalculator = AttendanceCalculator.getInstance();
    }

    @AfterEach
    void tearDown() {
        attendanceCalculator = null;
    }

    @Test
    void setCalculation() {
        // test
        attendanceCalculator.setCalculation();

        // verify
        Map<CountType, Integer> pointByCountType = attendanceCalculator.pointByCountType;
        assertEquals(WEEKDAY_POINT, pointByCountType.get(CountType.MONDAY));
        assertEquals(TRAINING_POINT, pointByCountType.get(CountType.WEDNESDAY));
        assertEquals(WEEKEND_POINT, pointByCountType.get(CountType.SATURDAY));
    }

    @Test
    void updateAttendanceData() {
        // set
        Attendant attendant = new Attendant("test");

        // test
        attendanceCalculator.updateAttendanceData(attendant);

        // verity
        assertEquals(0, attendant.getPoints());
        assertEquals(Grade.NORMAL, attendant.getGrade());
        assertTrue(attendant.isRemoved());
    }

    @Test
    void getTotalPoints() {
        // set
        Attendant attendant = new Attendant("test");

        // test
        int result = attendanceCalculator.getTotalPoints(attendant.getAttendanceCount());

        // verity
        assertEquals(0, result);
    }

    @Test
    void getGradeByTotalPoints() {
        // test and verity
        assertEquals(Grade.GOLD, attendanceCalculator.getGradeByTotalPoints(POINTS_FOR_GOLD));
        assertEquals(Grade.SILVER, attendanceCalculator.getGradeByTotalPoints(POINTS_FOR_SILVER));
        assertEquals(Grade.NORMAL, attendanceCalculator.getGradeByTotalPoints(0));
    }

    @Test
    void isAttendantToBeRemoved() {
        // set
        Attendant attendant = new Attendant("test");

        // test and verity
        assertTrue(attendanceCalculator.isAttendantToBeRemoved(attendant.getAttendanceCount()));
    }
}