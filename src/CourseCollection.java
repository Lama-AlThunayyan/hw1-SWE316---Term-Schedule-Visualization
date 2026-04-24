import java.util.*;

public class CourseCollection {

    private List<Course> courses;

    public CourseCollection() {
        courses = new ArrayList<>();
    }

   
    public void addCourse(Course course) {
        if (course == null) return;
        courses.add(course);
    }

    public List<Section> findSectionsByDayAndCrns(String day, List<Integer> crns) {
    List<Section> matchedSections = new ArrayList<>();

    for (Course c : courses) {
        for (Section s : c.getSections()) {
            if (crns.contains(s.getCRN()) && s.hasClassOn(day)) {
                matchedSections.add(s);
            }
        }
    }

    return matchedSections;
}




    public String displayCourses(List<Course> c){
        if (courses == null || courses.isEmpty()) {
        return "No courses found.";
    }

    StringBuilder sb = new StringBuilder();
        int index = 1;

        for (Course crs : c) {
            sb.append(index)
              .append("- ")
              .append(crs.getCode())
              .append(": ")
              .append(crs.getTitle())
              .append("\n");
            index++;}
    
    return sb.toString();
    }


    public List<Course> findCoursesByDayAndCrns(String day, List<Integer> crns) {
    List<Course> matchedCourses = new ArrayList<>();

    for (Course c : courses) {
        for (Section s : c.getSections()) {
            if (crns.contains(s.getCRN()) && s.hasClassOn(day)) {
                matchedCourses.add(c);
                break; 
            }
        }
    }

    return matchedCourses;
}

}

