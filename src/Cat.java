import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public class Cat extends Animal implements SerializableAnimal {

    public Cat(String name, int age) {
        super(name, age);
    }

    @Override
    public String makeSound() {
        return "Meow!";
    }

    @Override
    public String toTextFormat() {
        return "Cat," + name + "," + age;
    }

    @Override
    public byte[] toBinaryFormat() {
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream();
             DataOutputStream dos = new DataOutputStream(baos)) {
            
            dos.writeUTF("Cat");
            dos.writeUTF(name);
            dos.writeInt(age);
            
            return baos.toByteArray();
        } catch (IOException e) {
            return new byte[0];
        }
    }
}
