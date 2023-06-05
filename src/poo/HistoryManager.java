package poo;

import poo.data.DataHistory;

public class HistoryManager {
    public static Teenager Retrieve(Teenager teenager) {
        return DataHistory.Read(teenager.getForename() + teenager.getName());
    }

    public static void add(Teenager teenager, Teenager gest) {
        DataHistory.Write(gest, teenager.getForename() + teenager.getName());
    }
}
