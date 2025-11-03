import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ShelterFileManager {

    public static void saveAnimalsAsText(List<Animal> animals, String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Animal animal : animals) {
                if (animal instanceof SerializableAnimal) {
                    writer.println(((SerializableAnimal) animal).toTextFormat());
                }
            }
        }
    }

    public static void saveAnimalsAsBinary(List<Animal> animals, String filename) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(filename);
             DataOutputStream dos = new DataOutputStream(fos)) {
            
            for (Animal animal : animals) {
                if (animal instanceof SerializableAnimal) {
                    byte[] data = ((SerializableAnimal) animal).toBinaryFormat();
                    dos.write(data);
                }
            }
        }
    }

    public static List<Animal> loadAnimalsFromText(String filename) throws IOException {
        List<Animal> animals = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String type = parts[0].trim();
                    String name = parts[1].trim();
                    int age = Integer.parseInt(parts[2].trim());
                    
                    if ("Dog".equals(type)) {
                        animals.add(new Dog(name, age));
                    } else if ("Cat".equals(type)) {
                        animals.add(new Cat(name, age));
                    }
                }
            }
        }
        
        return animals;
    }

    public static List<Animal> loadAnimalsFromBinary(String filename) throws IOException {
        List<Animal> animals = new ArrayList<>();
        
        try (FileInputStream fis = new FileInputStream(filename);
             DataInputStream dis = new DataInputStream(fis)) {
            
            while (dis.available() > 0) {
                String type = dis.readUTF();
                String name = dis.readUTF();
                int age = dis.readInt();
                
                if ("Dog".equals(type)) {
                    animals.add(new Dog(name, age));
                } else if ("Cat".equals(type)) {
                    animals.add(new Cat(name, age));
                }
            }
        }
        
        return animals;
    }
}
