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

    @Override
    public String toString() {
        return "Teenager [id=" + id + ", name=" + name + ", requirements=" + requirements + "]";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + id;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        result = prime * result + ((requirements == null) ? 0 : requirements.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Teenager other = (Teenager) obj;
        if (id != other.id)
            return false;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        if (requirements == null) {
            if (other.requirements != null)
                return false;
        } else if (!requirements.equals(other.requirements))
            return false;
        return true;
    }
    
}
