package poo.data;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import poo.Teenager;

public class DataHistory {
    /**
     * Write from a Teeanger type and file to a binaryfile saved as <filename>
     * value.
     * 
     * @param teenager
     * @param fileName
     * @return void
     */
    public static void Write(Teenager teenager, String fileName) {
        try (FileOutputStream fileOut = new FileOutputStream(fileName);
                ObjectOutputStream out = new ObjectOutputStream(fileOut)) {

            out.writeObject(teenager);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Read from a binary file (filename) to Teenager type.
     * 
     * @param filename
     * @return Teenager of the specified file or null if the try fail
     * 
     */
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