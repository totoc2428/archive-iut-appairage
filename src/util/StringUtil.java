package util;

import java.util.ArrayList;

public class StringUtil {
    public static ArrayList<String> separateString(String str, String separator) {
        ArrayList<String> strList = new ArrayList<String>();
        int startIndex = 0;
        int endIndex = str.indexOf(separator);
        while (endIndex != -1) {
            strList.add(str.substring(startIndex, endIndex));
            startIndex = endIndex + separator.length();
            endIndex = str.indexOf(separator, startIndex);
        }
        strList.add(str.substring(startIndex));
        return strList;
    }
}
