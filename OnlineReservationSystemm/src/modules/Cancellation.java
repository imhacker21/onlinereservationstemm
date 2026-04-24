package modules;

public class Cancellation {

    public static boolean cancelTicketByPNR(int pnr) {
        return Reservation.cancelTicketByPNR(pnr);
    }
}
