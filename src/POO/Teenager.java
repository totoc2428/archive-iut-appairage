package POO;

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
<<<<<<< HEAD:src/POO/Teenager.java
        boolean compatible = true;
        for(Criterion criterion: this.requirements.keySet()){// rentre le critères dans le même ordres ?
            if (!criterion.equals((Object) teenager.requirements.get(criterion))) {
                compatible = false;
            }
        }
        return compatible;
=======
        return true;
>>>>>>> Anthony:src/Teenager.java
    }

    public void purgeInvalidRequirements () {
        ArrayList<Criterion> tmp = new ArrayList<>();
        for (Criterion criterion: requirements.keySet()) {
            if (!criterion.isValid()) tmp.add(criterion);// is not ?
        }
        for (Criterion criterion: tmp) {
            requirements.remove(criterion);
        }
    }
}
