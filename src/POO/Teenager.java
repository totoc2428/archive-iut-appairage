package POO;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Teenager {
    private int id;
    private String name;
    private String forename;
    private LocalDate birthDate;
    private HashMap<Criterion, String> requirements;
    private Country country;
    public Teenager(int id, String name, String forename, LocalDate birthDate, Country country) {
        this.id = id;
        this.name = name;
        this.forename = forename;
        this.birthDate = birthDate;
        this.requirements = new HashMap<Criterion, String>();
        this.country = country;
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
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + id;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        result = prime * result + ((forename == null) ? 0 : forename.hashCode());
        result = prime * result + ((birthDate == null) ? 0 : birthDate.hashCode());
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
        if (forename == null) {
            if (other.forename != null)
                return false;
        } else if (!forename.equals(other.forename))
            return false;
        if (birthDate == null) {
            if (other.birthDate != null)
                return false;
        } else if (!birthDate.equals(other.birthDate))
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
    public Country getCountry() {
        return country;
    }
    public HashMap<Criterion, String> getRequirements() {
        return requirements;
    }
    
    public boolean isCompatible(Teenager teenager){
        boolean res = true;
        ArrayList<String> hostFoods = new ArrayList<>(List.of(this.getCriterionValue("HOST_FOOD").split(",")));
        ArrayList<String> guestFoods = new ArrayList<>(List.of(teenager.getCriterionValue("GUEST_FOOD").split(",")));
        for (String hostFood: hostFoods) {
            res = res && !guestFoods.contains(hostFood);
        }
        if (this.getCriterionValue("HOST_HAS_ANIMAL").equals("yes") && teenager.getCriterionValue("GUEST_ANIMAL_ALLERGY").equals("yes")) {
            res = false;
        }
        return res;
    }

    public String getCriterionValue (String criterionString) {
        for (Criterion criterion: this.requirements.keySet()) {
            if (criterion.getLabel() == CriterionName.valueOf(criterionString))
                return criterion.getValue();
        }
        return null;
    public boolean IsFrancais(){//isBaguette
        return this.country == Country.FRANCE;
    }
}
