package mission1.attendancemanager;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

import static mission1.attendancemanager.AttendanceManagerApplication.FILE_PATH;
import static mission1.attendancemanager.Attendant.*;
import static org.junit.jupiter.api.Assertions.*;

class AttendanceManagerTest {

    AttendanceManager attendanceManager;

    @BeforeEach
    void setUp() {
        attendanceManager = AttendanceManager.getInstance();
    }

    @AfterEach
    void tearDown() {
        attendanceManager = null;
    }

    @Test
    void processData() {
        List<List<String>> data = new ArrayList<>();
        List<String> row = new ArrayList<>();
        row.add("ttt");
        row.add("monday");
        data.add(row);

        attendanceManager.processData(data);

        Attendant attendant = attendanceManager.getAttendant("ttt");
        assertEquals(1, attendant.getPoints());
        assertEquals(Grade.NORMAL, attendant.getGrade());
        assertTrue(attendant.isRemoved());
    }

    @Test
    void createAttendantIfAbsent() {
        assertFalse(attendanceManager.attendants.containsKey("ttt"));
        attendanceManager.createAttendantIfAbsent("ttt");
        assertTrue(attendanceManager.attendants.containsKey("ttt"));
    }

    @Test
    void getAttendant() {
        attendanceManager.getAttendant("tat");
        assertTrue(attendanceManager.attendants.containsKey("tat"));

    }

    @Test
    void extractDataFromFile() {
        assertDoesNotThrow(() -> {
            attendanceManager.extractDataFromFile(FILE_PATH);
        });
    }

    @Test
    void extractDataFromFileThrowException() {
        assertThrows(RuntimeException.class, () -> {
            attendanceManager.extractDataFromFile("test.txt");
        });
    }

    @Test
    void printData() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        attendanceManager.printData();
        assertTrue(outContent.toString().contains("Removed"));
        System.setOut(System.out);
    }

    @Test
    void printAttendantData() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        Attendant attendant = new Attendant("ttt");
        attendanceManager.printAttendantData(attendant);
        assertTrue(outContent.toString().contains("ttt"));
        System.setOut(System.out);
    }

    @Test
    void printRemovedAttendant() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        attendanceManager.printRemovedAttendant();
        assertTrue(outContent.toString().contains("Removed"));
        System.setOut(System.out);
    }
}