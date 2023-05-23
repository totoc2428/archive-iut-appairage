package POO;

import java.util.Objects;

import POO.exception.AnimalIncompatibleException;
import POO.exception.HistoryIncompatibleException;
import POO.exception.GenderIncompatibleException;

public class Criterion {
    private String value;
    private CriterionName label;

    public Criterion(String value, String label) {
        this.value = value;
        this.label = CriterionName.valueOf(label);
    }

    public boolean isValid () {
        try{
            if ((this.label == CriterionName.GUEST_ANIMAL_ALLERGY || this.label == CriterionName.HOST_HAS_ANIMAL) && (!this.value.equals("yes") && !this.value.equals("no"))) throw new AnimalIncompatibleException();
            else if (this.label == CriterionName.GENDER && !(this.value.equals("male") || this.value.equals("female") || this.value.equals("other"))) throw  new GenderIncompatibleException();
            else if (this.label == CriterionName.PAIR_GENDER && !(this.value == null || this.value.equals("male") || this.value.equals("female") || this.value.equals("other"))) throw new GenderIncompatibleException();
            else if (this.label != CriterionName.HISTORY || (this.value == null || this.value.equals("same") || this.value.equals("other"))) throw new HistoryIncompatibleException();
        }
        catch (AnimalIncompatibleException | GenderIncompatibleException | HistoryIncompatibleException  e ) {
            System.out.println(e.getMessage());
            return false;
        }
        return true;

    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Criterion criterion)) return false;

        if (!Objects.equals(value, criterion.value)) return false;
        return label == criterion.label;
    }

    @Override
    public int hashCode() {
        int result = value != null ? value.hashCode() : 0;
        result = 31 * result + (label != null ? label.hashCode() : 0);
        return result;
    }

    public String getValue() {
        return value;
    }
    public CriterionName getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return "Criterion [value=" + value + ", label=" + label + "]";
    }
}
