package services;

import entities.Flight;
import entities.Passenger;
import entities.Reservation;
import repositories.FlightRepository;
import repositories.PassengerRepository;
import repositories.ReservationRepository;

public class FluxioAirService {

    private PassengerRepository passengerRepo = new PassengerRepository();
    private FlightRepository flightRepo = new FlightRepository();
    private ReservationRepository reservationRepo = new ReservationRepository();

    public void registerPassenger(Passenger p) throws Exception {
        if (passengerRepo.findById(p.getId()) != null) {
            throw new Exception("Ya existe un pasajero con la cédula " + p.getId());
        }
        if (passengerRepo.findByPassport(p.getPassport()) != null) {
            throw new Exception("Ya existe un pasajero con el pasaporte " + p.getPassport());
        }
        if (!p.getEmail().contains("@")) {
            throw new Exception("El correo electrónico debe contener el símbolo @");
        }
        if (p.getAge() < 0) {
            throw new Exception("La edad no puede ser negativa.");
        }

        passengerRepo.save(p);
    }

    public void createFlight(Flight f) throws Exception {
        if (flightRepo.findByCode(f.getCode()) != null) {
            throw new Exception("Ya existe un vuelo con el código " + f.getCode());
        }
        if (f.getTotalCapacity() <= 0) {
            throw new Exception("La capacidad del avión debe ser mayor a 0.");
        }
        if (f.getBasePrice() <= 0) {
            throw new Exception("El precio base debe ser mayor a 0.");
        }

        flightRepo.save(f);
    }

    public void makeReservation(String reservationCode, String passengerId, String flightCode, int seats, String date) throws Exception {
        if (reservationRepo.findByCode(reservationCode) != null) {
            throw new Exception("Ya existe una reserva con el código " + reservationCode);
        }

        if (passengerRepo.findById(passengerId) == null) {
            throw new Exception("No se encontró el pasajero con esa cédula.");
        }

        if (seats < 1 || seats > 5) {
            throw new Exception("No se pueden reservar más de 5 asientos por reserva (ni menos de 1).");
        }

        Flight flight = flightRepo.findByCode(flightCode);

        if (flight == null) {
            throw new Exception("El vuelo " + flightCode + " no existe.");
        }

        if (!flight.getStatus().equals("Programado")) {
            throw new Exception("Solo se puede reservar en vuelos en estado Programado.");
        }

        if (flight.getAvailableSeats() < seats) {
            throw new Exception("No hay asientos disponibles para este vuelo.");
        }

        double totalPrice = flight.calculateFinalPrice() * seats;

        Reservation res = new Reservation(reservationCode, passengerId, flightCode, seats, date, totalPrice);
        reservationRepo.save(res);

        flight.setAvailableSeats(flight.getAvailableSeats() - seats);
    }

    public void cancelReservation(String reservationCode) throws Exception {
        Reservation res = reservationRepo.findByCode(reservationCode);

        if (res == null) {
            throw new Exception("No se encontró la reserva con ese código.");
        }

        if (res.getStatus().equals("Cancelada")) {
            throw new Exception("La reserva ya se encontraba cancelada.");
        }

        res.setStatus("Cancelada");

        Flight flight = flightRepo.findByCode(res.getFlightCode());
        if (flight != null) {
            flight.setAvailableSeats(flight.getAvailableSeats() + res.getSeatsCount());
        }
    }

    public int getTotalPassengers() {
        return passengerRepo.getPassengerList().size();
    }

    public Reservation searchReservationByCode(String code) throws Exception {
        Reservation res = reservationRepo.findByCode(code);

        if (res == null) {
            throw new Exception("No existe ninguna reserva con el código: " + code);
        }

        return res;
    }

    public void printReservationsByPassenger(String passengerId) throws Exception {
        boolean found = false;

        for (Reservation r : reservationRepo.getReservationList()) {
            if (r.getPassengerId().equals(passengerId)) {
                System.out.println(r);
                found = true;
            }
        }

        if (!found) {
            throw new Exception("Este pasajero no tiene reservas en el sistema.");
        }
    }
}