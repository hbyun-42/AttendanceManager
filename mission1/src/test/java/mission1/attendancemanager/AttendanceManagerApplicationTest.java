package mission1.attendancemanager;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AttendanceManagerApplicationTest {
    @Test
    void integrationTest() {
        assertDoesNotThrow(() -> new AttendanceManagerApplication().main(new String[0]));
    }
}