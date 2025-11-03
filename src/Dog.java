import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public class Dog extends Animal implements SerializableAnimal {

    public Dog(String name, int age) {
        super(name, age);
    }

    @Override
    public String makeSound() {
        return "Woof!";
    }

    @Override
    public String toTextFormat() {
        return "Dog," + name + "," + age;
    }

    @Override
    public byte[] toBinaryFormat() {
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream();
             DataOutputStream dos = new DataOutputStream(baos)) {
            
            dos.writeUTF("Dog");
            dos.writeUTF(name);
            dos.writeInt(age);
            
            return baos.toByteArray();
        } catch (IOException e) {
            return new byte[0];
        }
    }
}
