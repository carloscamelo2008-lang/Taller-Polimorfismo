package entities;

public class Reservation {
    private String reservationCode;
    private String passengerId;
    private String flightCode;
    private int seatsCount;
    private String date;
    private double totalPrice;
    private String status;

    public Reservation(String reservationCode, String passengerId, String flightCode, int seatsCount, String date, double totalPrice) {
        this.reservationCode = reservationCode;
        this.passengerId = passengerId;
        this.flightCode = flightCode;
        this.seatsCount = seatsCount;
        this.date = date;
        this.totalPrice = totalPrice;
        this.status = "Confirmada";
    }

    public String getReservationCode() {
        return reservationCode;
    }

    public void setReservationCode(String reservationCode) {
        this.reservationCode = reservationCode;
    }

    public String getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(String passengerId) {
        this.passengerId = passengerId;
    }

    public String getFlightCode() {
        return flightCode;
    }

    public void setFlightCode(String flightCode) {
        this.flightCode = flightCode;
    }

    public int getSeatsCount() {
        return seatsCount;
    }

    public void setSeatsCount(int seatsCount) {
        this.seatsCount = seatsCount;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "reservationCode='" + reservationCode + '\'' +
                ", passengerId='" + passengerId + '\'' +
                ", flightCode='" + flightCode + '\'' +
                ", seatsCount=" + seatsCount +
                ", date='" + date + '\'' +
                ", totalPrice=" + totalPrice +
                ", status='" + status + '\'' +
                '}';
    }
}