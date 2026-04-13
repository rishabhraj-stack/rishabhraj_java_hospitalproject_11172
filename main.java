import java.util.Scanner;

// Doctor Class
class Doctor {
    int id;
    String name;
    String specialization;

    Doctor(int id, String name, String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }
}

// Patient Class
class Patient {
    int id;
    String name;
    int age;

    Patient(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
}

// Appointment Class
class Appointment {
    Doctor doctor;
    Patient patient;
    String timeSlot;
    String status;

    Appointment(Doctor doctor, Patient patient, String timeSlot) {
        this.doctor = doctor;
        this.patient = patient;
        this.timeSlot = timeSlot;
        this.status = "Booked";
    }
}

// Appointment Manager Class
class AppointmentManager {
    Appointment[] appointments = new Appointment[100];
    int count = 0;

    // Check availability
    boolean isSlotAvailable(Doctor doctor, String time) {
        for (int i = 0; i < count; i++) {
            if (appointments[i].doctor.id == doctor.id &&
                appointments[i].timeSlot.equalsIgnoreCase(time) &&
                appointments[i].status.equals("Booked")) {
                return false;
            }
        }
        return true;
    }

    // Book appointment
    void bookAppointment(Doctor d, Patient p, String time) {
        if (isSlotAvailable(d, time)) {
            appointments[count++] = new Appointment(d, p, time);
            System.out.println("✅ Appointment booked successfully!");
        } else {
            System.out.println("❌ Slot not available!");
        }
    }

    // Cancel appointment
    void cancelAppointment(int patientId, String time) {
        for (int i = 0; i < count; i++) {
            if (appointments[i].patient.id == patientId &&
                appointments[i].timeSlot.equalsIgnoreCase(time) &&
                appointments[i].status.equals("Booked")) {
                
                appointments[i].status = "Cancelled";
                System.out.println("✅ Appointment cancelled successfully!");
                return;
            }
        }
        System.out.println("❌ Appointment not found!");
    }

    // Display all appointments
    void displayAppointments() {
        if (count == 0) {
            System.out.println("No appointments found.");
            return;
        }

        System.out.println("\n--- Appointment List ---");
        for (int i = 0; i < count; i++) {
            System.out.println(
                "Doctor: " + appointments[i].doctor.name +
                " | Patient: " + appointments[i].patient.name +
                " | Time: " + appointments[i].timeSlot +
                " | Status: " + appointments[i].status
            );
        }
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Sample Doctors
        Doctor d1 = new Doctor(1, "Dr. Sharma", "Cardiology");
        Doctor d2 = new Doctor(2, "Dr. Mehta", "Neurology");

        // Sample Patients
        Patient p1 = new Patient(1, "Rahul", 20);
        Patient p2 = new Patient(2, "Amit", 25);

        AppointmentManager manager = new AppointmentManager();

        int choice;

        do {
            System.out.println("\n===== Hospital Appointment System =====");
            System.out.println("1. Book Appointment");
            System.out.println("2. Cancel Appointment");
            System.out.println("3. View Appointments");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Select Doctor: 1. Dr. Sharma  2. Dr. Mehta");
                    int docChoice = sc.nextInt();

                    Doctor selectedDoctor = (docChoice == 1) ? d1 : d2;

                    System.out.println("Select Patient: 1. Rahul  2. Amit");
                    int patChoice = sc.nextInt();

                    Patient selectedPatient = (patChoice == 1) ? p1 : p2;

                    sc.nextLine(); // consume newline
                    System.out.print("Enter Time Slot (e.g., 10:00 AM): ");
                    String time = sc.nextLine();

                    manager.bookAppointment(selectedDoctor, selectedPatient, time);
                    break;

                case 2:
                    System.out.print("Enter Patient ID: ");
                    int pid = sc.nextInt();

                    sc.nextLine();
                    System.out.print("Enter Time Slot: ");
                    String cancelTime = sc.nextLine();

                    manager.cancelAppointment(pid, cancelTime);
                    break;

                case 3:
                    manager.displayAppointments();
                    break;

                case 4:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}