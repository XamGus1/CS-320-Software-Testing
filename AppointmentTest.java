
import static org.junit.jupiter.api.Assertions.*;

import java.util.Date;
import org.junit.jupiter.api.Test;

class AppointmentTest {

    // Generate a valid future date
    private Date futureDate() {
        return new Date(System.currentTimeMillis() + 86400000L);
    }

    // Test valid appointment creation
    @Test
    void testAppointmentCreation() {
        Date date = futureDate();

        Appointment appointment = new Appointment(
                "1234567890", date, "Doctor appointment");

        assertEquals("1234567890", appointment.getAppointmentId());
        assertEquals(date, appointment.getAppointmentDate());
        assertEquals("Doctor appointment", appointment.getDescription());
    }

    // Test null appointment ID
    @Test
    void testNullAppointmentId() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment(null, futureDate(), "Doctor appointment");
        });
    }

    // Test appointment ID exceeding 10 characters
    @Test
    void testAppointmentIdTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment("12345678901", futureDate(), "Appointment");
        });
    }

    // Test null appointment date
    @Test
    void testNullAppointmentDate() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment("12345", null, "Appointment");
        });
    }

    // Test appointment date in the past
    @Test
    void testPastAppointmentDate() {
        Date pastDate = new Date(System.currentTimeMillis() - 86400000L);

        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment("12345", pastDate, "Appointment");
        });
    }

    // Test null description
    @Test
    void testNullDescription() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment("12345", futureDate(), null);
        });
    }

    // Test description exceeding 50 characters
    @Test
    void testDescriptionTooLong() {
        String description = "123456789012345678901234567890123456789012345678901";

        assertThrows(IllegalArgumentException.class, () -> {
            new Appointment("12345", futureDate(), description);
        });
    }

    // Test description with exactly 50 characters
    @Test
    void testMaximumDescriptionLength() {
        String description = "12345678901234567890123456789012345678901234567890";

        Appointment appointment = new Appointment(
                "12345", futureDate(), description);

        assertEquals(description, appointment.getDescription());
    }

    // Test updating appointment date
    @Test
    void testUpdateAppointmentDate() {
        Appointment appointment = new Appointment(
                "12345", futureDate(), "Appointment");

        Date newDate = new Date(System.currentTimeMillis() + 172800000L);

        appointment.setAppointmentDate(newDate);

        assertEquals(newDate, appointment.getAppointmentDate());
    }

    // Test updating description
    @Test
    void testUpdateDescription() {
        Appointment appointment = new Appointment(
                "12345", futureDate(), "Appointment");

        appointment.setDescription("Updated appointment");

        assertEquals("Updated appointment", appointment.getDescription());
    }

    // Test invalid date update
    @Test
    void testInvalidDateUpdate() {
        Appointment appointment = new Appointment(
                "12345", futureDate(), "Appointment");

        assertThrows(IllegalArgumentException.class, () -> {
            appointment.setAppointmentDate(null);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            appointment.setAppointmentDate(new Date(0));
        });
    }

    // Test invalid description update
    @Test
    void testInvalidDescriptionUpdate() {
        Appointment appointment = new Appointment(
                "12345", futureDate(), "Appointment");

        assertThrows(IllegalArgumentException.class, () -> {
            appointment.setDescription(null);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            appointment.setDescription(
                "123456789012345678901234567890123456789012345678901");
        });
    }

    // Test protection against external date modification
    @Test
    void testDefensiveDateCopy() {
        Date date = futureDate();
        long originalTime = date.getTime();

        Appointment appointment = new Appointment(
                "12345", date, "Appointment");

        date.setTime(0);

        assertEquals(originalTime,
                appointment.getAppointmentDate().getTime());

        Date retrievedDate = appointment.getAppointmentDate();
        retrievedDate.setTime(0);

        assertEquals(originalTime,
                appointment.getAppointmentDate().getTime());
    }
}
