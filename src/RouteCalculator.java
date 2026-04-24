import java.util.*;

public class RouteCalculator {

    public static double calculateTotalDistance(List<Section> sections) {
    double totalDistance = 0.0;
    Building prevBuilding = null;

    for (Section section : sections) {
        Building current = section.getBuilding();

        if (current == null || current.getX() == null || current.getY() == null)
            continue;

        if (prevBuilding != null && !current.equals(prevBuilding)) {
            totalDistance += distanceBetween(prevBuilding, current);
        }

        prevBuilding = current;
    }

    return totalDistance;
}

private static double distanceBetween(Building a, Building b) {
    if (a == null || b == null) return 0.0;
    double dx = a.getX() - b.getX();
    double dy = a.getY() - b.getY();
    return Math.sqrt(dx * dx + dy * dy);
}

    public static Set<Building> getUniqueBuildings(List<Section> sections) {
        Set<Building> buildings = new HashSet<>();
        for (Section s : sections) {
            if (!s.isMissingBuilding() && s.getBuilding() != null) {
                buildings.add(s.getBuilding());
            }
        }
        return buildings;
    }

    public static void printRouteSummary(List<Section> sections) {
        for (Section s : sections) {
            String bldg = (s.getBuilding() != null) ? s.getBuilding().getBuildingNumber() : "N/A";
            System.out.println("   CRN " + s.getCRN() + " → " + bldg);
        }
        System.out.println("Total Distance = " + calculateTotalDistance(sections));
    }
}

