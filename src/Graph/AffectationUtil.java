package Graph;

import POO.CriterionName;
import POO.Teenager;

import java.util.ArrayList;

public class AffectationUtil {
    public static double weight (Teenager host, Teenager visitor) {
        double res = 0.0;
        // ArrayList<String> hostHobbies = host.getRequirements().get();
        // ArrayList<String> visitorHobbies =0;
        if (!host.compatibleWithGuest(visitor)) res += 9999.9;
        else {
            for (String hobby: hostHobbies) {
                if (visitorHobbies.contains(hobby)) res -= 1.0;
            }
        }
        return res;
    }
}
