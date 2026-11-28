
package database;

import models.Models.*;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DataStore implements Serializable {

    private static final long serialVersionUID = 1L;

    private static final String FILE_NAME = "equiptrack-data.ser";

    public List<Equipment> equipment = new ArrayList<>();
    public List<Person> borrowers = new ArrayList<>();
    public List<BorrowTransaction> transactions = new ArrayList<>();

    public static DataStore load() {

        File file = new File(FILE_NAME);

        if (file.exists()) {

            try (
                ObjectInputStream in =
                    new ObjectInputStream(
                        new FileInputStream(file)
                    )
            ) {

                DataStore data = (DataStore) in.readObject();

                data.addMissingSampleEquipment();

                data.save();

                return data;

            } catch (Exception ex) {

                System.err.println(
                    "Could not read saved data: " + ex.getMessage()
                );
            }
        }

        DataStore data = new DataStore();

        data.seed();
        data.save();

        return data;
    }

    public void save() {

        try (
            ObjectOutputStream out =
                new ObjectOutputStream(
                    new FileOutputStream(FILE_NAME)
                )
        ) {

            out.writeObject(this);

        } catch (IOException ex) {

            throw new RuntimeException(
                "Unable to save records: " + ex.getMessage(),
                ex
            );
        }
    }

    // INITIAL SAMPLE DATA

    private void seed() {

        // 20 EQUIPMENT ITEMS

        equipment.add(new Equipment(
            "EQ-001", "Laptop", "Computer", 10, "Good"
        ));

        equipment.add(new Equipment(
            "EQ-002", "Projector", "Presentation", 5, "Good"
        ));

        equipment.add(new Equipment(
            "EQ-003", "HDMI Cable", "Accessory", 15, "Good"
        ));

        equipment.add(new Equipment(
            "EQ-004", "Microphone", "Audio", 8, "Good"
        ));

        equipment.add(new Equipment(
            "EQ-005", "Extension Cord", "Electrical", 12, "Good"
        ));

        equipment.add(new Equipment(
            "EQ-006", "Desktop Computer", "Computer", 8, "Good"
        ));

        equipment.add(new Equipment(
            "EQ-007", "Printer", "Office Equipment", 4, "Good"
        ));

        equipment.add(new Equipment(
            "EQ-008", "Keyboard", "Computer Accessory", 15, "Good"
        ));

        equipment.add(new Equipment(
            "EQ-009", "Mouse", "Computer Accessory", 20, "Good"
        ));

        equipment.add(new Equipment(
            "EQ-010", "Webcam", "Computer Accessory", 10, "Good"
        ));

        equipment.add(new Equipment(
            "EQ-011", "Speaker", "Audio", 6, "Good"
        ));

        equipment.add(new Equipment(
            "EQ-012", "Whiteboard", "Classroom Equipment", 5, "Good"
        ));

        equipment.add(new Equipment(
            "EQ-013", "Digital Camera", "Photography", 4, "Good"
        ));

        equipment.add(new Equipment(
            "EQ-014", "Tripod", "Photography", 6, "Good"
        ));

        equipment.add(new Equipment(
            "EQ-015", "Projector Screen", "Presentation", 5, "Good"
        ));

        equipment.add(new Equipment(
            "EQ-016", "Monitor", "Computer", 8, "Good"
        ));

        equipment.add(new Equipment(
            "EQ-017", "Wireless Router", "Networking", 5, "Good"
        ));

        equipment.add(new Equipment(
            "EQ-018", "Headset", "Computer Accessory", 12, "Good"
        ));

        equipment.add(new Equipment(
            "EQ-019", "Power Strip", "Electrical", 10, "Good"
        ));

        equipment.add(new Equipment(
            "EQ-020", "Tablet", "Computer", 6, "Good"
        ));

        // SAMPLE BORROWERS

        borrowers.add(
            new Student(
                "2026-0001",
                "Juan Dela Cruz",
                "BS Information Technology"
            )
        );

        borrowers.add(
            new Faculty(
                "FAC-001",
                "Maria Santos",
                "College of Computer Studies"
            )
        );
    }

    // ADD MISSING EQUIPMENT WITHOUT DELETING EXISTING RECORDS

    private void addMissingSampleEquipment() {

        addIfMissing(
            "EQ-006", "Desktop Computer",
            "Computer", 8, "Good"
        );

        addIfMissing(
            "EQ-007", "Printer",
            "Office Equipment", 4, "Good"
        );

        addIfMissing(
            "EQ-008", "Keyboard",
            "Computer Accessory", 15, "Good"
        );

        addIfMissing(
            "EQ-009", "Mouse",
            "Computer Accessory", 20, "Good"
        );

        addIfMissing(
            "EQ-010", "Webcam",
            "Computer Accessory", 10, "Good"
        );

        addIfMissing(
            "EQ-011", "Speaker",
            "Audio", 6, "Good"
        );

        addIfMissing(
            "EQ-012", "Whiteboard",
            "Classroom Equipment", 5, "Good"
        );

        addIfMissing(
            "EQ-013", "Digital Camera",
            "Photography", 4, "Good"
        );

        addIfMissing(
            "EQ-014", "Tripod",
            "Photography", 6, "Good"
        );

        addIfMissing(
            "EQ-015", "Projector Screen",
            "Presentation", 5, "Good"
        );

        addIfMissing(
            "EQ-016", "Monitor",
            "Computer", 8, "Good"
        );

        addIfMissing(
            "EQ-017", "Wireless Router",
            "Networking", 5, "Good"
        );

        addIfMissing(
            "EQ-018", "Headset",
            "Computer Accessory", 12, "Good"
        );

        addIfMissing(
            "EQ-019", "Power Strip",
            "Electrical", 10, "Good"
        );

        addIfMissing(
            "EQ-020", "Tablet",
            "Computer", 6, "Good"
        );
    }

    // CHECK IF EQUIPMENT ALREADY EXISTS

    private void addIfMissing(
        String id,
        String name,
        String category,
        int quantity,
        String condition
    ) {

        for (Equipment e : equipment) {

            if (e.getId().equalsIgnoreCase(id)) {
                return;
            }
        }

        equipment.add(
            new Equipment(
                id,
                name,
                category,
                quantity,
                condition
            )
        );
    }
}
