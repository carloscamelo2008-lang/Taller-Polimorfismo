import entities.DomesticFlight;
import entities.InternationalFlight;
import entities.Passenger;
import entities.Reservation;
import services.FluxioAirService;

import java.util.Scanner;
//Carlos Eduardo Camelo Montaño y Estaban Mejia
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FluxioAirService fluxioAirService = new FluxioAirService();
        int option;

        do {
            System.out.println("\n===== SISTEMA DE GESTIÓN FLUXIOAIR =====");
            System.out.println("1. Registrar nuevo pasajero");
            System.out.println("2. Crear vuelo nacional");
            System.out.println("3. Crear vuelo internacional");
            System.out.println("4. Realizar reserva");
            System.out.println("5. Cancelar reserva");
            System.out.println("6. Ver total de pasajeros");
            System.out.println("7. Consultar reserva por código");
            System.out.println("8. Consultar reservas de un pasajero");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    registerPassenger(scanner, fluxioAirService);
                    break;
                case 2:
                    createDomesticFlight(scanner, fluxioAirService);
                    break;
                case 3:
                    createInternationalFlight(scanner, fluxioAirService);
                    break;
                case 4:
                    makeReservation(scanner, fluxioAirService);
                    break;
                case 5:
                    cancelReservation(scanner, fluxioAirService);
                    break;
                case 6:
                    printTotalPassengers(fluxioAirService);
                    break;
                case 7:
                    searchReservation(scanner, fluxioAirService);
                    break;
                case 8:
                    searchPassengerReservations(scanner, fluxioAirService);
                    break;
                case 0:
                    System.out.println("¡Gracias por utilizar el sistema FluxioAir!");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (option != 0);

        scanner.close();
    }

    static void registerPassenger(Scanner sc, FluxioAirService service) {
        try {
            System.out.println("\n--- REGISTRO DE PASAJERO ---");
            System.out.print("Cédula: ");
            String id = sc.nextLine();
            System.out.print("Nombres: ");
            String firstName = sc.nextLine();
            System.out.print("Apellidos: ");
            String lastName = sc.nextLine();
            System.out.print("Edad: ");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.print("Email (debe contener @): ");
            String email = sc.nextLine();
            System.out.print("Teléfono: ");
            String phone = sc.nextLine();
            System.out.print("Pasaporte: ");
            String passport = sc.nextLine();
            System.out.print("Nacionalidad: ");
            String nationality = sc.nextLine();

            Passenger p = new Passenger(id, firstName, lastName, age, email, phone, passport, nationality);
            service.registerPassenger(p);

            System.out.println("Pasajero registrado exitosamente.");
        } catch (Exception e) {
            System.out.println("Ocurrió un error: " + e.getMessage());
        } finally {
            System.out.println("Fin del proceso de registro de pasajero.");
        }
    }

    static void createDomesticFlight(Scanner sc, FluxioAirService service) {
        try {
            System.out.println("\n--- CREAR VUELO NACIONAL ---");
            System.out.print("Código (ej. GA001): ");
            String code = sc.nextLine();
            System.out.print("Origen: ");
            String origin = sc.nextLine();
            System.out.print("Destino: ");
            String destination = sc.nextLine();
            System.out.print("Fecha (DD/MM/YYYY): ");
            String date = sc.nextLine();
            System.out.print("Hora de salida (HH:MM): ");
            String departureTime = sc.nextLine();
            System.out.print("Hora de llegada (HH:MM): ");
            String arrivalTime = sc.nextLine();
            System.out.print("Capacidad total de asientos: ");
            int totalCapacity = sc.nextInt();
            System.out.print("Precio base: ");
            double basePrice = sc.nextDouble();
            System.out.print("Duración estimada (horas): ");
            double duration = sc.nextDouble();
            System.out.print("¿Incluye alimentación? (true/false): ");
            boolean food = sc.nextBoolean();
            sc.nextLine();

            DomesticFlight df = new DomesticFlight(code, origin, destination, date, departureTime, arrivalTime, totalCapacity, basePrice, duration, food);
            service.createFlight(df);

            System.out.println("Vuelo nacional creado exitosamente.");
        } catch (Exception e) {
            System.out.println("Ocurrió un error: " + e.getMessage());
        } finally {
            System.out.println("Fin del proceso de creación de vuelo nacional.");
        }
    }

    static void createInternationalFlight(Scanner sc, FluxioAirService service) {
        try {
            System.out.println("\n--- CREAR VUELO INTERNACIONAL ---");
            System.out.print("Código (ej. GA002): ");
            String code = sc.nextLine();
            System.out.print("Origen: ");
            String origin = sc.nextLine();
            System.out.print("Destino: ");
            String destination = sc.nextLine();
            System.out.print("Fecha (DD/MM/YYYY): ");
            String date = sc.nextLine();
            System.out.print("Hora de salida (HH:MM): ");
            String departureTime = sc.nextLine();
            System.out.print("Hora de llegada (HH:MM): ");
            String arrivalTime = sc.nextLine();
            System.out.print("Capacidad total de asientos: ");
            int totalCapacity = sc.nextInt();
            System.out.print("Precio base: ");
            double basePrice = sc.nextDouble();
            sc.nextLine();

            System.out.print("País de destino: ");
            String country = sc.nextLine();
            System.out.print("¿Requiere visa? (true/false): ");
            boolean visa = sc.nextBoolean();
            System.out.print("Cargo internacional (impuestos): ");
            double tax = sc.nextDouble();
            sc.nextLine();

            InternationalFlight inf = new InternationalFlight(code, origin, destination, date, departureTime, arrivalTime, totalCapacity, basePrice, country, visa, tax);
            service.createFlight(inf);

            System.out.println("Vuelo internacional creado exitosamente.");
        } catch (Exception e) {
            System.out.println("Ocurrió un error: " + e.getMessage());
        } finally {
            System.out.println("Fin del proceso de creación de vuelo internacional.");
        }
    }

    static void makeReservation(Scanner sc, FluxioAirService service) {
        try {
            System.out.println("\n--- REALIZAR RESERVA ---");
            System.out.print("Código de reserva (ej. R001): ");
            String code = sc.nextLine();
            System.out.print("Cédula del pasajero: ");
            String passengerId = sc.nextLine();
            System.out.print("Código del vuelo: ");
            String flightCode = sc.nextLine();
            System.out.print("Cantidad de asientos a reservar (1-5): ");
            int seats = sc.nextInt();
            sc.nextLine();
            System.out.print("Fecha de la reserva: ");
            String date = sc.nextLine();

            service.makeReservation(code, passengerId, flightCode, seats, date);

            System.out.println("Reserva creada exitosamente.");
        } catch (Exception e) {
            System.out.println("Ocurrió un error: " + e.getMessage());
        } finally {
            System.out.println("Fin del proceso de reserva.");
        }
    }

    static void cancelReservation(Scanner sc, FluxioAirService service) {
        try {
            System.out.println("\n--- CANCELAR RESERVA ---");
            System.out.print("Ingrese el código de la reserva: ");
            String code = sc.nextLine();

            service.cancelReservation(code);

            System.out.println("Reserva cancelada exitosamente.");
        } catch (Exception e) {
            System.out.println("Ocurrió un error: " + e.getMessage());
        } finally {
            System.out.println("Fin del proceso de cancelación.");
        }
    }

    static void printTotalPassengers(FluxioAirService service) {
        try {
            int total = service.getTotalPassengers();
            System.out.println("Total de pasajeros registrados en FluxioAir: " + total);
        } catch (Exception e) {
            System.out.println("Ocurrió un error: " + e.getMessage());
        } finally {
            System.out.println("Fin del proceso de consulta de total de pasajeros.");
        }
    }

    static void searchReservation(Scanner sc, FluxioAirService service) {
        try {
            System.out.println("\n--- CONSULTAR RESERVA ---");
            System.out.print("Ingrese el código de la reserva: ");
            String code = sc.nextLine();

            Reservation res = service.searchReservationByCode(code);
            System.out.println("Información de la reserva:");
            System.out.println(res);
        } catch (Exception e) {
            System.out.println("Ocurrió un error: " + e.getMessage());
        } finally {
            System.out.println("Fin del proceso de consulta de reserva.");
        }
    }

    static void searchPassengerReservations(Scanner sc, FluxioAirService service) {
        try {
            System.out.println("\n--- RESERVAS POR PASAJERO ---");
            System.out.print("Ingrese la cédula del pasajero: ");
            String passengerId = sc.nextLine();

            service.printReservationsByPassenger(passengerId);
        } catch (Exception e) {
            System.out.println("Ocurrió un error: " + e.getMessage());
        } finally {
            System.out.println("Fin del proceso de consulta de reservas por pasajero.");
        }
    }
}