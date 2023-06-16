package poo;

import poo.exception.criterion.InvalidAnimalException;
import poo.exception.criterion.InvalidGenderException;
import poo.exception.criterion.InvalidHistoryException;

import java.util.Objects;

public class Criterion {
    private final String value;
    private final CriterionName label;

    public Criterion(String value, String label) {
        this.value = value;
        this.label = CriterionName.valueOf(label.toUpperCase());
    }

    public boolean isValid() {
        try {
            if ((this.label == CriterionName.GUEST_ANIMAL_ALLERGY || this.label == CriterionName.HOST_HAS_ANIMAL)
                    && (!this.value.equals("yes") && !this.value.equals("no")))
                throw new InvalidAnimalException();
            else if (this.label == CriterionName.GENDER
                    && !(this.value.equals("male") || this.value.equals("female") || this.value.equals("other")))
                throw new InvalidGenderException();
            else if (this.label == CriterionName.PAIR_GENDER && !(this.value.equals("") || this.value.equals("male")
                    || this.value.equals("female") || this.value.equals("other")))
                throw new InvalidGenderException();
            else if (this.label == CriterionName.HISTORY
                    && !(this.value.equals("") || this.value.equals("same") || this.value.equals("other")))
                throw new InvalidHistoryException();
        } catch (InvalidAnimalException | InvalidGenderException | InvalidHistoryException e) {
            System.out.println(e.getMessage());
            return false;
        }
        return true;

    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Criterion criterion))
            return false;
        if (!Objects.equals(value, criterion.value))
            return false;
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
