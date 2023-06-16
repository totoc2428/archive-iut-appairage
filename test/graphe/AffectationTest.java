package graphe;

import fr.ulille.but.sae2_02.graphes.Arete;
import fr.ulille.but.sae2_02.graphes.CalculAffectation;
import fr.ulille.but.sae2_02.graphes.GrapheNonOrienteValue;
import graph.AffectationUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import poo.Country;
import poo.Criterion;
import poo.CriterionName;
import poo.Teenager;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class AffectationTest {
    private GrapheNonOrienteValue<Teenager> graphe;
    private Teenager host1, host2, host3;
    private Teenager visitor1, visitor2, visitor3;
    private List<Teenager> hosts;
    private List<Teenager> guests;


    @BeforeEach
    public void initialization() {
        graphe = new GrapheNonOrienteValue<>();
        visitor1 = new Teenager(1, "A", "Adonia", LocalDate.now(), Country.FRANCE);
        visitor2 = new Teenager(2, "B","Bellatrix",LocalDate.now(), Country.FRANCE);
        visitor3 = new Teenager(3, "C","Callista",LocalDate.now(), Country.FRANCE);
        guests = new ArrayList<>(List.of(visitor1, visitor2, visitor3));

        host1 = new Teenager(4, "X","Xolag",LocalDate.now(), Country.FRANCE);
        host2 = new Teenager(5, "Y","Yak",LocalDate.now(), Country.FRANCE);
        host3 = new Teenager(6, "Z","Zander",LocalDate.now(), Country.FRANCE);
        hosts = new ArrayList<>(List.of(host1, host2, host3));

        Criterion yes = new Criterion("yes", "GUEST_ANIMAL_ALLERGY");
        Criterion no = new Criterion("no", "GUEST_ANIMAL_ALLERGY");

        Criterion h1 = new Criterion("sports,technology", "HOBBIES");
        Criterion h2 = new Criterion("culture,science", "HOBBIES");
        Criterion h3 = new Criterion("science,reading", "HOBBIES");
        Criterion h4 = new Criterion("culture,technology", "HOBBIES");
        Criterion h5 = new Criterion("technology", "HOBBIES");

        visitor1.setRequirements(new HashMap<>(Map.of(CriterionName.GUEST_ANIMAL_ALLERGY, no, CriterionName.HOBBIES, h1, CriterionName.GUEST_FOOD, new Criterion("", "GUEST_FOOD"))));
        visitor2.setRequirements(new HashMap<>(Map.of(CriterionName.GUEST_ANIMAL_ALLERGY, yes, CriterionName.HOBBIES, h2, CriterionName.GUEST_FOOD, new Criterion("", "GUEST_FOOD"))));
        visitor3.setRequirements(new HashMap<>(Map.of(CriterionName.GUEST_ANIMAL_ALLERGY, no, CriterionName.HOBBIES, h3, CriterionName.GUEST_FOOD, new Criterion("", "GUEST_FOOD"))));

        host1.setRequirements(new HashMap<>(Map.of(CriterionName.HOST_HAS_ANIMAL, no, CriterionName.HOBBIES, h4, CriterionName.HOST_FOOD, new Criterion("", "HOST_FOOD"))));
        host2.setRequirements(new HashMap<>(Map.of(CriterionName.HOST_HAS_ANIMAL, yes, CriterionName.HOBBIES, h3, CriterionName.HOST_FOOD, new Criterion("", "HOST_FOOD"))));
        host3.setRequirements(new HashMap<>(Map.of(CriterionName.HOST_HAS_ANIMAL, no, CriterionName.HOBBIES, h5, CriterionName.HOST_FOOD, new Criterion("", "HOST_FOOD"))));
    }

    @Test
    public void AffectationV1 () {
        for (Teenager visitor: guests) {
            graphe.ajouterSommet(visitor);
        }
        for (Teenager host: hosts) {
            graphe.ajouterSommet(host);
        }
        for (Teenager visitor: guests) {
            for (Teenager host: hosts) {
                graphe.ajouterArete(visitor, host, AffectationUtil.weight(host, visitor));
            }
        }

        List<Arete<Teenager>> aretes = new CalculAffectation<>(graphe, hosts, guests).calculerAffectation();

        HashMap<Teenager, Teenager> expectedAffectation = new HashMap<>(Map.of(visitor1, host3, visitor2, host1, visitor3, host2));
        HashMap<Teenager, Teenager> actualAffectation = new HashMap<>();

        for (Arete<Teenager> arete: aretes) {
            actualAffectation.put(arete.getExtremite1(), arete.getExtremite2());
        }
        assertEquals(expectedAffectation, actualAffectation);
    }
}
