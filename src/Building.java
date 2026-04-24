import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Building {
    private String buildingNumber;
    private Integer x;
    private Integer y;


    private static final Map<String, int[]> coordinatesMap = new HashMap<>();

    static {
        coordinatesMap.put("1", new int[]{90, 100});
        coordinatesMap.put("2", new int[]{90, 100});
        coordinatesMap.put("3", new int[]{110, 90});
        coordinatesMap.put("4", new int[]{150, 100});
        coordinatesMap.put("9", new int[]{240, 220});
        coordinatesMap.put("59", new int[]{250, 150});
        coordinatesMap.put("7", new int[]{200, 190});
        coordinatesMap.put("6", new int[]{200, 150});
        coordinatesMap.put("5", new int[]{170, 120});
        coordinatesMap.put("63", new int[]{110, 30});
        coordinatesMap.put("22", new int[]{300, 250});
        coordinatesMap.put("24", new int[]{335, 327});
        coordinatesMap.put("11", new int[]{280, 330});
        coordinatesMap.put("78", new int[]{400, 300});
        coordinatesMap.put("76", new int[]{380, 300});
    }

    public Building(String buildingNumber) {
        this.buildingNumber = buildingNumber;
        if (coordinatesMap.containsKey(buildingNumber)) {
            int[] coords = coordinatesMap.get(buildingNumber);
            this.x = coords[0];
            this.y = coords[1];
        } else {
            this.x = null;
            this.y = null;
        }
    }

    public Integer getX(){ return x;}
    public Integer getY(){ return y;}

    public String getBuildingNumber() { return buildingNumber; }
    

        @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Building building = (Building) o;
        return Objects.equals(buildingNumber, building.buildingNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(buildingNumber);
    }

}

