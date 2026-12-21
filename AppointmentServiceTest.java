
import static org.junit.jupiter.api.Assertions.*;

import java.util.Date;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AppointmentServiceTest {

    private AppointmentService service;

    @BeforeEach
    void setUp() {
        service = new AppointmentService();
    }

    // Generate a valid future date
    private Date futureDate() {
        return new Date(System.currentTimeMillis() + 86400000L);
    }

    // Test adding an appointment
    @Test
    void testAddAppointment() {
        Appointment appointment = new Appointment(
                "12345", futureDate(), "Doctor appointment");

        service.addAppointment(appointment);

        assertEquals(appointment, service.getAppointment("12345"));
    }

    // Test adding multiple unique appointments
    @Test
    void testAddMultipleAppointments() {
        Appointment first = new Appointment(
                "12345", futureDate(), "Doctor appointment");

        Appointment second = new Appointment(
                "67890", futureDate(), "Dentist appointment");

        service.addAppointment(first);
        service.addAppointment(second);

        assertEquals(first, service.getAppointment("12345"));
        assertEquals(second, service.getAppointment("67890"));
    }

    // Test duplicate appointment ID
    @Test
    void testDuplicateAppointmentId() {
        Appointment first = new Appointment(
                "12345", futureDate(), "First appointment");

        Appointment second = new Appointment(
                "12345", futureDate(), "Second appointment");

        service.addAppointment(first);

        assertThrows(IllegalArgumentException.class, () -> {
            service.addAppointment(second);
        });

        assertEquals(first, service.getAppointment("12345"));
    }

    // Test adding a null appointment
    @Test
    void testAddNullAppointment() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.addAppointment(null);
        });
    }

    // Test deleting an appointment
    @Test
    void testDeleteAppointment() {
        Appointment appointment = new Appointment(
                "12345", futureDate(), "Doctor appointment");

        service.addAppointment(appointment);
        service.deleteAppointment("12345");

        assertNull(service.getAppointment("12345"));
    }

    // Test deleting a nonexistent appointment
    @Test
    void testDeleteNonexistentAppointment() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteAppointment("99999");
        });
    }

    // Test retrieving a nonexistent appointment
    @Test
    void testGetNonexistentAppointment() {
        assertNull(service.getAppointment("99999"));
    }

    // Test deleting only the selected appointment
    @Test
    void testDeleteSpecificAppointment() {
        Appointment first = new Appointment(
                "12345", futureDate(), "First appointment");

        Appointment second = new Appointment(
                "67890", futureDate(), "Second appointment");

        service.addAppointment(first);
        service.addAppointment(second);

        service.deleteAppointment("12345");

        assertNull(service.getAppointment("12345"));
        assertEquals(second, service.getAppointment("67890"));
    }
}
