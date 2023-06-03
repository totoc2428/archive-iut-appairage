package POO;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class DataHistory {
    public static void Write(Teenager teenager, String fileName) {
        try (FileOutputStream fileOut = new FileOutputStream(fileName);
                ObjectOutputStream out = new ObjectOutputStream(fileOut)) {

            out.writeObject(teenager);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Teenager Read(String filename) {
        try (FileInputStream fileIn = new FileInputStream("serialized.obj");
                ObjectInputStream in = new ObjectInputStream(fileIn)) {

            Teenager teenager = (Teenager) in.readObject(); // Désérialisation de l'objet

            return teenager;
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;

    }
}