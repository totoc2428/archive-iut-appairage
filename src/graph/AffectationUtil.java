package graph;

import fr.ulille.but.sae2_02.graphes.Arete;
import fr.ulille.but.sae2_02.graphes.CalculAffectation;
import fr.ulille.but.sae2_02.graphes.GrapheNonOrienteValue;
import poo.*;

import java.util.ArrayList;
import java.util.List;

public class AffectationUtil {
    public static double weight(Teenager host, Teenager visitor) {
        ArrayList<String> hostHobbies = new ArrayList<>(
                List.of(host.getCriterionValue(CriterionName.HOBBIES).split(",")));
        ArrayList<String> visitorHobbies = new ArrayList<>(
                List.of(visitor.getCriterionValue(CriterionName.HOBBIES).split(",")));
        double res = 0;
        if (!host.compatibleWithGuest(visitor))
            res += 999.99;
        for (String hostHobby : hostHobbies) {
            if (visitorHobbies.contains(hostHobby))
                res -= 1;
        }
        return res;
    }

    public static double advancedWeight(Teenager host, Teenager visitor) {
        for (CriterionName criterionName: CriterionName.values()) {
            host.addRequirements(criterionName, new Criterion("",  criterionName.name()));
            visitor.addRequirements(criterionName, new Criterion("",  criterionName.name()));
        }
        double res = weight(host, visitor);
        ArrayList<String> hostFoods = new ArrayList<>(
                List.of(host.getCriterionValue(CriterionName.HOST_FOOD).split(",")));
        ArrayList<String> visitorFoods = new ArrayList<>(
                List.of(visitor.getCriterionValue(CriterionName.HOST_FOOD).split(",")));
        for (String visitorFood : visitorFoods) {
            if (hostFoods.contains(visitorFood))
                res -= 5;
            else
                res += 20;
        }

        if (host.getCriterionValue(CriterionName.GENDER).equals(visitor.getCriterionValue(CriterionName.PAIR_GENDER))
                && host.getCriterionValue(CriterionName.PAIR_GENDER)
                        .equals(visitor.getCriterionValue(CriterionName.GENDER))) {
            res -= 5;
        } else {
            res += 5;
        }

        if (HistoryManager.Retrieve(host) != null && HistoryManager.Retrieve(host).equals(visitor)) {
            if (host.getCriterionValue(CriterionName.HISTORY).equals("same") && visitor.getCriterionValue(CriterionName.HISTORY).equals("same")) {
                res -= 10;
            } else if (host.getCriterionValue(CriterionName.HISTORY).equals("other") || visitor.getCriterionValue(CriterionName.HISTORY).equals("other")) {
                res +=10;
            }
        }

        return res;
    }

    public static List<Arete<Teenager>> makeAffectation(List<Teenager> teenagers, Country guestCountry, Country hostCountry) {
        GrapheNonOrienteValue<Teenager> graph = new GrapheNonOrienteValue<>();
        List<Teenager> guestCountryTeens = new ArrayList<>(), tmpGuest = new ArrayList<>();
        List<Teenager> hostCountryTeens = new ArrayList<>(), tmpHost = new ArrayList<>();
        for (Teenager teenager : teenagers) {
            if (teenager.getCountry() == guestCountry)
                tmpGuest.add(teenager);
            else if (teenager.getCountry() == hostCountry)
                tmpHost.add(teenager);
        }
        if (tmpHost.size() != tmpGuest.size()) {
            int i = 0;
            while (i < tmpGuest.size() && i < tmpHost.size()) {
                guestCountryTeens.add(tmpGuest.get(i));
                hostCountryTeens.add(tmpHost.get(i));
                i++;
            }
        }
        for (Teenager teenager : guestCountryTeens) {
            graph.ajouterSommet(teenager);
        }
        for (Teenager teenager : hostCountryTeens) {
            graph.ajouterSommet(teenager);
        }
        for (Teenager guest : guestCountryTeens) {
            for (Teenager host : hostCountryTeens) {
                graph.ajouterArete(host, guest, AffectationUtil.advancedWeight(host, guest));
            }
        }
        CalculAffectation<Teenager> calculAffectationTeens = new CalculAffectation<>(graph, guestCountryTeens, hostCountryTeens);
        return calculAffectationTeens.calculerAffectation();
    }
}
