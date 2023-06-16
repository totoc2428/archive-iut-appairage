package poo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Teenager {
    private final int id;
    private  String name;
    private  String forename;
    private  LocalDate birthDate;
    private HashMap<CriterionName, Criterion> requirements;
    private  Country country;

    /**
     * Constructor of type Teenager :
     *
     * @param id        id du teenager
     * @param name      le nom de famille du teenager
     * @param forename  le prénom du teenager
     * @param birthDate la date de naissance du teenager
     * @param country   le pays d'origine du teenager
     */
    public Teenager(int id, String name, String forename, LocalDate birthDate, Country country) {
        this.id = id;
        this.name = name;
        this.forename = forename;
        this.birthDate = birthDate;
        this.requirements = new HashMap<>();
        this.country = country;
    }

    /**
     * Return a boolean : the value of the teenager parameter with the instance of
     * the teenager and if the criterion of the two teenager are compatible.
     *
     * @param teenager un autre teenager pour vérifier la compatibilité
     * @return boolean ? true is compatible with the guest false else.
     */
    public boolean compatibleWithGuest(Teenager teenager) {
        ArrayList<String> hostFoods = new ArrayList<>(List.of(this.getCriterionValue("HOST_FOOD").split(",")));
        ArrayList<String> guestFoods = new ArrayList<>(List.of(teenager.getCriterionValue("GUEST_FOOD").split(",")));

        boolean res = hostFoods.containsAll(guestFoods);

        boolean hostHasAnimal = this.getCriterionValue("HOST_HAS_ANIMAL").equals("yes");
        boolean guestHasAnimalAllergy = teenager.getCriterionValue("GUEST_ANIMAL_ALLERGY").equals("yes");
        res = res && !(hostHasAnimal && guestHasAnimalAllergy);

        return res && !equals(teenager);
    }

    /**
     * Purge invalid requirements of the hashmap requirements. If the specified value
     * of requirements mismatch with the value of specified type CriterionName the
     * criterion key (Criterion name) and his value is removed.
     */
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

    /**
     * The methods to set requirements of the Teenager instance. This method will be
     * automaticlly call the public void method purgeInvalidRequirements()
     *
     * @param requirements les critères à mettre dans le teenager
     */
    public void setRequirements(HashMap<CriterionName, Criterion> requirements) {
        this.requirements = requirements;
        this.purgeInvalidRequirements();
    }

    public void addRequirements(CriterionName criterionName, Criterion criterion) {
        this.requirements.putIfAbsent(criterionName, criterion);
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

    /**
     * @return boolean ? true if the Teenager instance is French or false if is not.
     */
    public boolean IsFrancais() {
        return this.country == Country.FRANCE;
    }

    public int getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setForename(String forename) {
        this.forename = forename;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public void setCountry(Country country) {
        this.country = country;
    }
}
