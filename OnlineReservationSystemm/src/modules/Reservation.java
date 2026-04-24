package modules;

import java.util.ArrayList;
import java.util.List;

public class Reservation {

    public static List<String> tickets = new ArrayList<>();
    public static int pnrCounter = 1000;

    public static String getTicketByPNR(int pnr) {
        for(String t : tickets) {
            if(t.startsWith(pnr + ":")) return t;
        }
        return null;
    }

    public static boolean cancelTicketByPNR(int pnr) {
        String t = getTicketByPNR(pnr);
        if(t != null) {
            tickets.remove(t);
            return true;
        }
        return false;
    }
}
