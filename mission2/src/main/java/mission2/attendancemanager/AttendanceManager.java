package mission2.attendancemanager;

import java.io.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class AttendanceManager {

    Map<String, Attendant> attendants = new ConcurrentHashMap<>();

    private static AttendanceManager attendanceManager;

    private AttendanceManager() {}

    public static AttendanceManager getInstance() {
        if(attendanceManager == null)
            attendanceManager = new AttendanceManager();
        return attendanceManager;
    }

    public void processData(List<List<String>> data) {
        attendants.clear();

        for(List<String> row : data) {
            String name = row.get(0);
            String countType = row.get(1);

            Attendant attendant = getAttendant(name);
            attendant.increaseAttendance(countType);
        }

        attendants.forEach((name, attendant) -> {
            AttendanceCalculator.getInstance().updateAttendanceData(attendant);
        });
    }

    public void createAttendantIfAbsent(String name) {
        if (!attendants.containsKey(name)) {
            Attendant attendant = new Attendant(name);
            attendants.put(name, attendant);
        }
    }


    public Attendant getAttendant(String name) {
        createAttendantIfAbsent(name);
        return attendants.get(name);
    }

    public List<List<String>> extractDataFromFile(String fileName) {
        List<List<String>> data = new ArrayList<>();
        try (InputStream in = getClass().getClassLoader().getResourceAsStream(fileName);
            InputStreamReader inputStreamReader = new InputStreamReader(Objects.requireNonNull(in));
            BufferedReader br = new BufferedReader(inputStreamReader)) {
                while (true) {
                    String line = br.readLine();
                    if (line == null) break;
                    List<String> record = Arrays.asList(line.split("\\s+"));
                    data.add(record);
                }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return data;
    }

    public void printData() {
        attendants.forEach((name, attendant) -> {
            printAttendantData(attendant);
        });
        System.out.println();

        printRemovedAttendant();
    }

    public void printAttendantData(Attendant attendant) {
        System.out.print("NAME : " + attendant.getName() + ", ");
        System.out.print("POINT : " + attendant.getPoints() + ", ");
        System.out.print("GRADE : " + attendant.getGrade().toString());
        System.out.println();
    }

    public void printRemovedAttendant() {
        System.out.println("Removed player");
        System.out.println("==============");
        attendants.forEach((name, attendant) -> {
            if (attendant.isRemoved()) {
                System.out.println(attendant.getName());
            }
        });
    }
}