import java.util.*;

public class Course {
    private String code;       
    private String title;      
    private String department;
    private List<Section> sections; 

    public Course(String code, String title, String department) {
        this.code = code;
        this.title = title;
        this.department = department;
        this.sections = new ArrayList<>();
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getDepartment(){
        return department;
    }

    public List<Section> getSections() {
        return sections;
    }

    public void addSection(Section section) {
        if (section != null && !sections.contains(section)) {
            sections.add(section);
        }
    }


}

