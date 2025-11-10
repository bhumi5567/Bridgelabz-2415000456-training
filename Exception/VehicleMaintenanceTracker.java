import java.time.LocalDate;

class ServiceOverdueException extends Exception { ServiceOverdueException(String m){super(m);} }
class InvalidMileageException extends Exception { InvalidMileageException(String m){super(m);} }

public class VehicleMaintenanceTracker {
    static void checkMaintenance(LocalDate serviceDate, int mileage)
            throws ServiceOverdueException, InvalidMileageException {
        if (serviceDate.isBefore(LocalDate.now()))
            throw new ServiceOverdueException("Service date is overdue!");
        if (mileage < 0)
            throw new InvalidMileageException("Invalid mileage reading!");
        System.out.println("Maintenance check OK!");
    }

    public static void main(String[] args) {
        try {
            checkMaintenance(LocalDate.now().minusDays(3), -10);
        } catch (ServiceOverdueException | InvalidMileageException e) {
            System.out.println(e.getMessage());
        }
    }
}
