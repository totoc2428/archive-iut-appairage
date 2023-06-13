package ihm;

public class TeenRow {
    private String name;
    private String foreName;
    private String country;
    private String affectedName;
    private String affectedForeName;
    private String affectedCountry;

    public TeenRow(String country, String name, String foreName, String affectedCountry, String affectedName,
            String affectedForeName) {
        this.name = name;
        this.foreName = foreName;
        this.country = country;
        this.affectedName = affectedName == null ? "N/A" : affectedName;
        this.affectedForeName = affectedForeName == null ? "N/A" : affectedForeName;
        this.affectedCountry = affectedCountry == null ? "N/A" : affectedCountry;
    }

    public TeenRow(String country, String name, String foreName) {
        this(country, foreName, foreName, null, null, null);
    }

    public String getName() {
        return name;
    }

    public String getForeName() {
        return foreName;
    }

    public String getCountry() {
        return country;
    }

    public String getAffectedName() {
        return affectedName;
    }

    public String getAffectedForeName() {
        return affectedForeName;
    }

    public String getAffectedCountry() {
        return affectedCountry;
    }

}
