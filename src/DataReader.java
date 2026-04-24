import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class DataReader { 
    private String filePath;

    public DataReader(String filePath) {
        this.filePath = filePath;
    }

    public CourseCollection readData() {
        CourseCollection collection = new CourseCollection();
        Map<String, Course> courseMap = new HashMap<>();

        try (Scanner scanner = new Scanner(new File(filePath))) {
            if (scanner.hasNextLine()) scanner.nextLine(); 

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(",");
                parts = ensureLength(parts, 13); 

                
                int CRN = parseInt(parts[1], -1);
                String courseCode = parts[2].trim();
                String dept = parts[3].trim();
                String sectionCode = parts[4].trim();
                String title = parts[5].trim();
                String type = parts[6].trim();
                String instr = parts[12].trim();

                String days = defaultIfEmpty(parts[7], "X"); // If empty it will have X
                Integer startTime = parseIntNullable(parts[8]); // start time
                Integer endTime = parseIntNullable(parts[9]); // end time
                String buildingNum = defaultIfEmpty(parts[10], "Unassigned");
                String room = defaultIfEmpty(parts[11], "TBD");

                
                Building building = new Building(buildingNum);

                Section section = new Section(CRN, building, room, type, instr, courseCode, startTime, endTime);

                
                for (char c: days.toCharArray())
                    section.addClassDay(String.valueOf(c));
                
                

                Course course = courseMap.get(courseCode);
                if (course == null) {
                    course = new Course(courseCode, title, dept);
                    courseMap.put(courseCode, course);
                    collection.addCourse(course);
                }

                course.addSection(section);
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filePath);
        }
        return collection;
    }

    
    private Integer parseIntNullable(String value) {
        try {
            if (value == null || value.trim().isEmpty()) return null;
            return Integer.parseInt(value.trim());
        } catch (Exception e) {
            return null;
        }
    }
    
    private String defaultIfEmpty(String value, String def) {
        if (value == null || value.trim().isEmpty()) return def;
        return value.trim();
    }
    
    private String[] ensureLength(String[] arr, int len) {
        if (arr.length >= len) return arr;
        String[] result = new String[len];
        for (int i = 0; i < len; i++) {
            result[i] = (i < arr.length) ? arr[i] : "";
        }
        return result;
    }
    
    private int parseInt(String value, int def) {
        try {
            return Integer.parseInt(value.trim());
        } catch (Exception e) {
            return def;
        }
    }
}

