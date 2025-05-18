package current;
//Classe Obsolèt,contenu passé dans Criteria
public enum SpecificCountryRule {
    FRANCE("oneHobbyAtLeast"),
    ZORIZRIZRIZOR("infiniteHobbiesAtLeast");
    // insérer plus...

    private final String rule ;

    SpecificCountryRule(String rule) {
        this.rule = rule ;
    }

    public String getRule() {
        return this.rule;
    }
}