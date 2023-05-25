package Graph;

import POO.Teenager;

import java.util.ArrayList;
import java.util.List;

public class AffectationUtil {
    public static double weight (Teenager host, Teenager visitor) {
        ArrayList<String> hostHobbies = new ArrayList<>(List.of(host.getCriterionValue("HOBBIES").split(",")));
        ArrayList<String> visitorHobbies = new ArrayList<>(List.of(visitor.getCriterionValue("HOBBIES").split(",")));
        double res = 0;
        if (!host.compatibleWithGuest(visitor)) res += 999.99;
        for (String hostHobby: hostHobbies) {
            if (visitorHobbies.contains(hostHobby)) res -= 1;
        }
        return res;
    }
}
