import java.util.ArrayList;
import java.util.HashMap;

public class Teenager {
    private int id;
    private String name;
    private HashMap<Criterion, String> requirements;

    public Teenager(int id, String name) {
        this.id = id;
        this.name = name;
        this.requirements = new HashMap<>();
    }

    public boolean compatibleWithGuest(Teenager teenager) {

    }

    public void purgeInvalidRequirements () {

    }
}
