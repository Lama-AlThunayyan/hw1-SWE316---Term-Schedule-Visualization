import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.awt.image.BufferedImage;

public class MainFrame extends JFrame {
    private JTextField inputField;
    private JTextArea outputArea;
    private JPanel buttonPanel;
    private JLabel imageLabel;
    private DataReader reader;
    private CourseCollection courses;
    private RouteCalculator routeCalculator;


    public MainFrame() {
        setTitle("Weekly Output App");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        reader = new DataReader("C:\\Users\\lama_\\Downloads\\Term Schedule 251.csv");
        courses = reader.readData();
        routeCalculator = new RouteCalculator();

        initializeComponents();
        addComponentsToFrame();



        setVisible(true);
    }

  
    private void initializeComponents() {
        createInputField();
        createOutputArea();
        createImageLabel();
        createButtonPanel();
    }

    
    private void createInputField() {
        inputField = new JTextField();
    }

    
    private void createOutputArea() {
        outputArea = new JTextArea();
        outputArea.setEditable(false);
    }

    
    private void createImageLabel() {
        ImageIcon icon = new ImageIcon("C:\\Users\\lama_\\OneDrive\\Desktop\\HW1-SWE316\\hw1\\src\\resources\\KFUPM Map.png");
        imageLabel = new JLabel(icon);
    }


    private void drawRouteOnMap(List<Section> sections) {
    ImageIcon icon = new ImageIcon("C:\\Users\\lama_\\OneDrive\\Desktop\\HW1-SWE316\\hw1\\src\\resources\\KFUPM Map.png");
    Image baseImage = icon.getImage();

  
    Image drawnImage = new BufferedImage(baseImage.getWidth(null), baseImage.getHeight(null), BufferedImage.TYPE_INT_ARGB);
    Graphics2D g2d = (Graphics2D) drawnImage.getGraphics();
    g2d.drawImage(baseImage, 0, 0, null);

    g2d.setColor(Color.RED);
    g2d.setStroke(new BasicStroke(3));

    Building prev = null;
    for (Section s : sections) {
        Building b = s.getBuilding();
        if (b == null ||  b.getX() == null || b.getY() == null) continue;

        int x = b.getX();
        int y = b.getY();

        g2d.fillOval(x - 5, y - 5, 10, 10);

        if (prev != null && prev.getX() != null && prev.getY() != null) {
            g2d.drawLine(prev.getX(), prev.getY(), x, y);
        }

        prev = b;
    }

    g2d.dispose();
    imageLabel.setIcon(new ImageIcon(drawnImage));
}

    
    private void createButtonPanel() {
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 1, 5, 5));

        String[] days = {"U", "M", "T", "W", "R"};
        for (String d : days) {
            JButton btn = new JButton(d);
            btn.addActionListener(createDayButtonAction(d));
            buttonPanel.add(btn);
        }
    }

    
    private ActionListener createDayButtonAction(String day) {
        return e -> {
            String crnText = inputField.getText().trim();
            String[] crnParts = crnText.split("\\s+");
            List<Integer> crnList = new ArrayList<>();
                for (String part : crnParts) {
                    try {
                        crnList.add(Integer.parseInt(part));
                    } catch (NumberFormatException ex) {
                        System.out.println("Invalid CRN ignored: " + part);
 }
        }

            switch (day) {
                case "U":
                    outputArea.setText("Selected Day: Sunday\n");
    
                    break;
                case "M":
                    outputArea.setText("Selected Day: Monday\n");
                    break;
                case "T":
                    outputArea.setText("Selected Day: Tuesday\n");
                    break;
                case "W":
                    outputArea.setText("Selected Day: Wednesday\n");
                    break;
                case "R":
                    outputArea.setText("Selected Day: Thursday\n");
                    break;
                default:
                    outputArea.setText("Invalid day");
                    break;
            }
            outputArea.append("Number of courses: " + courses.findCoursesByDayAndCrns(day, crnList).size());
            outputArea.append("\n" + courses.displayCourses(courses.findCoursesByDayAndCrns(day, crnList)));
            outputArea.append("Number of different buildings: " + (routeCalculator.getUniqueBuildings(courses.findSectionsByDayAndCrns(day, crnList))).size());
            List<Section> routeSections = courses.findSectionsByDayAndCrns(day, crnList);
            drawRouteOnMap(routeSections);
            outputArea.append("\nTotal distance: " + String.format("%.2f", RouteCalculator.calculateTotalDistance(routeSections)) + " pixels\n");
            
        };
    }

    
    private void addComponentsToFrame() {
        add(inputField, BorderLayout.NORTH);
        add(imageLabel, BorderLayout.WEST);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.EAST);
    }

    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame app = new MainFrame();
        });
    }
}

