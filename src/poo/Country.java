package poo;

/**
 * The enum Country.
 */
public enum Country {
    /**
     * France country.
     */
    FRANCE("\uD83C\uDDEB\uD83C\uDDF7", "France"),
    /**
     * Italy country.
     */
    ITALY("\uD83C\uDDEE\uD83C\uDDF9", "Italie"),
    /**
     * Germany country.
     */
    GERMANY("\uD83C\uDDE9\uD83C\uDDEA", "Allemagne"),
    /**
     * Spain country.
     */
    SPAIN("\uD83C\uDDEA\uD83C\uDDF8", "Espagne");

    private final String emoji;
    private final String frenchValue;

    Country(String emoji, String frenchValue) {
        this.emoji = emoji;
        this.frenchValue = frenchValue;
    }

    public static String emojiToFrenchValue(String emoji) {
        for (Country c : Country.values()) {
            if (c.getEmoji().equals(emoji)) {
                return c.getFrenchValue();
            }
        }
        return null;
    }

    public static String frenchValueToEmoji(String frenchValue) {
        for (Country c : Country.values()) {
            if (c.getFrenchValue().equals(frenchValue)) {
                return c.getEmoji();
            }
        }
        return null;
    }

    public static Country frenchValueToCountry(String frenchValue) {
        for (Country c : Country.values()) {
            if (c.getFrenchValue().equals(frenchValue)) {
                return c;
            }
        }
        return null;
    }

    public String getEmoji() {
        return emoji;
    }

    public String getFrenchValue() {
        return frenchValue;
    }
}