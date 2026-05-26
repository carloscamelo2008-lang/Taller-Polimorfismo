package repositories;

import entities.Reservation;
import java.util.ArrayList;

public class ReservationRepository {
    private ArrayList<Reservation> reservationList = new ArrayList<>();

    public void save(Reservation reservation) {
        reservationList.add(reservation);
    }

    public ArrayList<Reservation> getReservationList() {
        return reservationList;
    }

    public Reservation findByCode(String code) {
        for (Reservation r : reservationList) {
            if (r.getReservationCode().equals(code)) {
                return r;
            }
        }
        return null;
    }
}