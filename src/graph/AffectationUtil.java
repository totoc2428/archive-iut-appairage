package graph;

import poo.Criterion;
import poo.CriterionName;
import poo.HistoryManager;
import poo.Teenager;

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
}
