
import java.util.HashMap;
import java.util.Map;

public class AppointmentService {

    private final Map<String, Appointment> appointments = new HashMap<>();

    // Add an appointment
    public void addAppointment(Appointment appointment) {

        if (appointment == null) {
            throw new IllegalArgumentException("Appointment cannot be null");
        }

        if (appointments.containsKey(appointment.getAppointmentId())) {
            throw new IllegalArgumentException("Appointment ID already exists");
        }

        appointments.put(appointment.getAppointmentId(), appointment);
    }

    // Delete an appointment
    public void deleteAppointment(String appointmentId) {

        if (!appointments.containsKey(appointmentId)) {
            throw new IllegalArgumentException("Appointment not found");
        }

        appointments.remove(appointmentId);
    }

    // Retrieve an appointment
    public Appointment getAppointment(String appointmentId) {
        return appointments.get(appointmentId);
    }
}
