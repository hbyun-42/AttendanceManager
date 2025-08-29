package mission2.attendancemanager;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;
import static mission2.attendancemanager.Attendant.*;
import static org.junit.jupiter.api.Assertions.*;

class AttendantTest {

    Attendant attendant;

    @BeforeEach
    void setUp() {
        attendant = new Attendant("test");
    }

    @AfterEach
    void tearDown() {
        attendant = null;
    }

    @Test
    void getAttendanceCount() {
        // test
        Map<Attendant.CountType, Integer> attendanceCount = attendant.getAttendanceCount();

        // verify
        assertEquals(0, attendanceCount.get(CountType.MONDAY));
    }

    @Test
    void getName() {
        assertEquals("test", attendant.getName());
    }

    @Test
    void getPoints() {
        assertEquals(0, attendant.getPoints());
    }

    @Test
    void getGrade() {
        assertEquals(Grade.NORMAL, attendant.getGrade());
    }

    @Test
    void isRemoved() {
        assertFalse(attendant.isRemoved());
    }

    @Test
    void setAttendanceData() {
        attendant.setAttendanceData(1, Grade.GOLD, true);
        assertEquals(1, attendant.getPoints());
        assertEquals(Grade.GOLD, attendant.getGrade());
        attendant.setAttendanceData(1, Grade.GOLD, false);
    }

    @Test
    void increaseAttendance() {
        attendant.increaseAttendance("Monday");
        assertEquals(1, attendant.getAttendanceCount().get(CountType.MONDAY));
    }

    @Test
    void increaseAttendanceThrowException() {
        assertThrows(IllegalArgumentException.class, () -> attendant.increaseAttendance("test"));
    }
}