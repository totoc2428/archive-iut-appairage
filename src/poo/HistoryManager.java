package poo;

import poo.data.DataHistory;

public class HistoryManager {
    public static Teenager Retrieve(Teenager teenager) {
        return DataHistory.Read(teenager.getForename() + teenager.getName());
    }

    public static void add(Teenager teenager, Teenager guest) {
        DataHistory.Write(guest, teenager.getForename() + teenager.getName());
    }
}
