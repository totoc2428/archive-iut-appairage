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
<<<<<<< HEAD
        return true;
=======
        return true;// A finir 
>>>>>>> Charles
    }

    public void purgeInvalidRequirements () {
        ArrayList<Criterion> tmp = new ArrayList<>();
        for (Criterion criterion: requirements.keySet()) {
            if (!criterion.isValid()) tmp.add(criterion);
        }
        for (Criterion criterion: tmp) {
            requirements.remove(criterion);
        }
    }
}
