package poo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Teenager {
    private int id;
    private String name;
    private String forename;
    private LocalDate birthDate;
    private HashMap<CriterionName, Criterion> requirements;
    private Country country;

    public Teenager(int id, String name, String forename, LocalDate birthDate, Country country) {
        this.id = id;
        this.name = name;
        this.forename = forename;
        this.birthDate = birthDate;
        this.requirements = new HashMap<>();
        this.country = country;
    }

    public boolean compatibleWithGuest(Teenager teenager) {
        boolean res = true;
        ArrayList<String> hostFoods = new ArrayList<>(List.of(this.getCriterionValue("HOST_FOOD").split(",")));
        ArrayList<String> guestFoods = new ArrayList<>(List.of(teenager.getCriterionValue("GUEST_FOOD").split(",")));
        for (String hostFood : hostFoods) {
            res = res && !guestFoods.contains(hostFood);
        }
        if (this.getCriterionValue("HOST_HAS_ANIMAL").equals("yes")
                && teenager.getCriterionValue("GUEST_ANIMAL_ALLERGY").equals("yes")) {
            res = false;
        }
        return res;
    }

    public void purgeInvalidRequirements() {
        ArrayList<CriterionName> tmp = new ArrayList<>();
        for (Criterion criterion : requirements.values()) {
            if (!criterion.isValid())
                tmp.add(criterion.getLabel());
        }
        for (CriterionName criterion : tmp) {
            requirements.remove(criterion);
        }
    }

    @Override
    public String toString() {
        return "Teenager [id=" + id + ", name=" + name + ", forename = " + forename + ", requirements=" + requirements
                + "]";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Teenager teenager))
            return false;

        if (id != teenager.id)
            return false;
        if (!name.equals(teenager.name))
            return false;
        if (!forename.equals(teenager.forename))
            return false;
        if (!birthDate.equals(teenager.birthDate))
            return false;
        if (!requirements.equals(teenager.requirements))
            return false;
        return country == teenager.country;
    }

    @Override
    public int hashCode() {
        int result = id;
        result = 31 * result + name.hashCode();
        result = 31 * result + forename.hashCode();
        result = 31 * result + birthDate.hashCode();
        result = 31 * result + requirements.hashCode();
        result = 31 * result + country.hashCode();
        return result;
    }

    public void setRequirements(HashMap<CriterionName, Criterion> requirements) {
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

    public HashMap<CriterionName, Criterion> getRequirements() {
        return requirements;
    }

    public String getCriterionValue(String criterionString) {
        return this.requirements.get(CriterionName.valueOf(criterionString.toUpperCase())).getValue();
    }

    public String getCriterionValue(CriterionName criterionName) {
        return this.requirements.get(criterionName).getValue();
    }

    public String getName() {
        return name;
    }

    public boolean IsFrancais() {// isBaguette
        return this.country == Country.FRANCE;
    }
}
