package POO;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

public class Teenager {
    private int id;
    private String name;
    private String forename;
    private LocalDate birthDate;
    private HashMap<Criterion, String> requirements;
    //private ArrayList<String> hobbyList;

    public Teenager(int id, String name, String forename, LocalDate birthDate) {
        this.id = id;
        this.name = name;
        this.forename = forename;
        this.birthDate = birthDate;
        this.requirements = new HashMap<>();
        //this.hobbyList = new ArrayList<String>();
    }

    public boolean compatibleWithGuest(Teenager teenager) {
        boolean compatible = true;
        for(Criterion criterion: this.requirements.keySet()){
            if (!criterion.equals(teenager.requirements.get(criterion))) {
                compatible = false;
            }
        }
        return compatible;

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

    @Override
    public String toString() {
        return "Teenager [id=" + id + ", name=" + name + ", requirements=" + requirements + "]";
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

    public void setRequirements(HashMap<Criterion, String> requirements) {
        this.requirements = requirements;
        this.purgeInvalidRequirements();
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public String getForename() {
        return forename;
    }
    
    public HashMap<Criterion, String> getRequirements() {
        return requirements;
    }
    
    public boolean isCompatible(Teenager teenager){
        if(!this.equals(teenager)){
            for ( Criterion tmp  : requirements.keySet()) {
                if(teenager.getRequirements().containsKey(tmp)){
                    return true;
                }
            }
        }
        return false;
    }
}
