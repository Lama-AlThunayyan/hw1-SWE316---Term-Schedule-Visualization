import java.util.*;

public class Section {
    private int crn;
    private Building building;
    private String room;
    private String type;
    private String instructor;
    private List<String> classDays;
    private String code;
    private Integer start;
    private Integer end;

    private boolean missingBuilding;
    private boolean missingRoom;
    private boolean missingDays;

    public Section(int crn, Building building, String room, String type, String instructor, String code, Integer start, Integer end) {
        this.crn = crn;
        this.building = building;
        this.room=room;
        this.type=type;
        this.instructor=instructor;
        this.code=code;
        this.start = start;
        this.end=end;
        this.classDays = new ArrayList<>();
        updateMissingFlags();
    }

    public int getCRN() {
        return crn;}

    public String getSecCode(){
        return code;
    }

    public Building getBuilding() {
        return building;
    }


    public String getRoom() {
        return room;
    }


    public String getType() {
        return type;
    }


    public String getInstructor() {
        return instructor;
    }

    public void addClassDay(String day) {
        classDays.add(day);
        updateMissingFlags();
    }

    public boolean hasClassOn(String day) {
        return classDays.contains(day);
    }
  
    private void updateMissingFlags() {
        this.missingBuilding = (building == null || building.getBuildingNumber() == null || building.getBuildingNumber().isEmpty());
        this.missingRoom = (room == null || room.isEmpty());
        this.missingDays = (classDays == null || classDays.isEmpty());
    }

    public boolean isMissingBuilding() {
        return missingBuilding;
    }

    public boolean isMissingRoom() {
        return missingRoom;
    }

    public boolean isMissingDays() {
        return missingDays;
    }


}

