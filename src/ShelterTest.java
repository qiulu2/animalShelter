import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ShelterTest {

    public static void testSaveAndLoad() {
        System.out.println("=== Save/Load Test ===\n");
        
        List<Animal> animals = createTestAnimals();
        
        testTextFileSaveLoad(animals);
        testBinaryFileSaveLoad(animals);
        
        System.out.println("\n=== All Tests Completed ===");
    }

    private static List<Animal> createTestAnimals() {
        List<Animal> animals = new ArrayList<>();
        animals.add(new Dog("Buddy", 3));
        animals.add(new Cat("Whiskers", 2));
        animals.add(new Dog("Max", 5));
        animals.add(new Cat("Luna", 1));
        animals.add(new Dog("Charlie", 4));
        return animals;
    }

    private static void testTextFileSaveLoad(List<Animal> animals) {
        System.out.println("Test case 1: Text File");
        try {
            ShelterFileManager.saveAnimalsAsText(animals, "animals.txt");
            System.out.println("✓ Saved");
            
            List<Animal> loaded = ShelterFileManager.loadAnimalsFromText("animals.txt");
            System.out.println("✓ Loaded");
            
            if (loaded.size() == animals.size()) {
                System.out.println("✓ Animal count: " + loaded.size());
            } else {
                System.out.println("✗ Animal count mismatch");
            }
            
            System.out.println("\nLoaded animals:");
            for (Animal animal : loaded) {
                System.out.println("  - " + animal);
            }
            
        } catch (IOException e) {
            System.err.println("✗ Test failed: " + e.getMessage());
        }
    }

    private static void testBinaryFileSaveLoad(List<Animal> animals) {
        System.out.println("\nTest case 2: Binary File");
        try {
            ShelterFileManager.saveAnimalsAsBinary(animals, "animals.dat");
            System.out.println("✓ Saved");
            
            List<Animal> loaded = ShelterFileManager.loadAnimalsFromBinary("animals.dat");
            System.out.println("✓ Loaded");
            
            if (loaded.size() == animals.size()) {
                System.out.println("✓ Animal count: " + loaded.size());
            } else {
                System.out.println("✗ Animal count mismatch");
            }
            
            System.out.println("\nLoaded animals:");
            for (Animal animal : loaded) {
                System.out.println("  - " + animal);
            }
            
        } catch (IOException e) {
            System.err.println("✗ Test failed: " + e.getMessage());
        }
    }
}
