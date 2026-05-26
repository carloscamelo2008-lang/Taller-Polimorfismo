package repositories;

import entities.Flight;
import java.util.ArrayList;

public class FlightRepository {
    private ArrayList<Flight> flightList = new ArrayList<>();

    public void save(Flight flight) {
        flightList.add(flight);
    }

    public ArrayList<Flight> getFlightList() {
        return flightList;
    }

    public Flight findByCode(String code) {
        for (Flight f : flightList) {
            if (f.getCode().equals(code)) {
                return f;
            }
        }
        return null;
    }
}