package Graph;

import POO.Teenager;

public class AffectationUtil {
    public static double weight (Teenager host, Teenager visitor) {
        double res = 0.0;
        if (!host.compatibleWithGuest(visitor)) res += 9999.9;
        else {

        }
    }
}
