package attendancemanager;

import java.util.List;
import java.util.Map;

public class AttendanceManagerApplication {

    public static void main(String[] args) {
        Attendance attendance = new Attendance();
        List<List<String>> attendanceData = attendance.readFile("attendance_weekday_500.txt");
        attendance.gg(attendanceData);
        attendance.cal();
    }

}
