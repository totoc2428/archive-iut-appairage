package devOO;

public enum CriterionName {
    GUEST_ANIMAL_ALLERGY ('B'), HOST_HAS_ANIMAL ('B'),
    GUEST_FOOD ('T'), HOST_FOOD ('T'),
    HOBBIES ('T'),
    GENDER ('T'), PAIR_GENDER ('T'),
    HISTORY ('T');
    private final char TYPE;

    CriterionName (char TYPE) {
        this.TYPE = TYPE;
    }

    public char getType () {
        return TYPE;
    }
}
