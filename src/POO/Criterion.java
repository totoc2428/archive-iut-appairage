package POO;
import java.util.Objects;

public class Criterion {
    private String value;
    private CriterionName label;

    public Criterion(String value, CriterionName label) {
        this.value = value;
        this.label = label;
    }

    public boolean isValid () {
        if ((this.label == CriterionName.GUEST_ANIMAL_ALLERGY || this.label == CriterionName.HOST_HAS_ANIMAL) && (!this.value.equals("yes") && !this.value.equals("no"))) return false;
        if (this.label == CriterionName.GENDER && !(this.value.equals("male") || this.value.equals("female") || this.value.equals("other"))) return false;
        if (this.label == CriterionName.PAIR_GENDER && !(this.value == null || this.value.equals("male") || this.value.equals("female") || this.value.equals("other"))) return false;
        return this.label != CriterionName.HISTORY || (this.value == null || this.value.equals("same") || this.value.equals("other"));
    }
}
