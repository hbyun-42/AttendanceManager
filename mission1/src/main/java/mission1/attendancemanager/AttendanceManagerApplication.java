package mission1.attendancemanager;

import java.util.List;

public class AttendanceManagerApplication {

    static final String FILE_PATH = "attendance_weekday_500.txt";

    public static void main(String[] args) {
        AttendanceManager attendanceManager = AttendanceManager.getInstance();
        List<List<String>> attendanceData = attendanceManager.extractDataFromFile(FILE_PATH);
        attendanceManager.processData(attendanceData);
        attendanceManager.printData();
    }

}
