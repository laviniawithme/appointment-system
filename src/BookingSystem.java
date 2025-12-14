import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BookingSystem {

    // Veri Saklama
    private Map<Integer, Customer> customers = new HashMap<>();
    private Map<Integer, Employee> employees = new HashMap<>();
    private Map<Integer, Service> services = new HashMap<>();
    private Map<Integer, Appointment> appointments = new HashMap<>();

    private int nextCustomerId = 1;
    private int nextEmployeeId = 1;
    private int nextServiceId = 1;
    private int nextAppointmentId = 1;

    public BookingSystem() {

    }

    public Customer addCustomer(String name, String phoneNumber) {
        Customer customer = new Customer(nextCustomerId, name, phoneNumber);

        customers.put(nextCustomerId, customer);
        nextCustomerId++;
        return customer;
    }

    public Employee addEmployee(String name, LocalTime startTime, LocalTime endTime) {
        Employee employee = new Employee(nextEmployeeId, name, startTime, endTime);

        employees.put(nextEmployeeId, employee);
        nextEmployeeId++;
        return employee;
    }

    public Service addService(String name, int defaultDurationTime, BigDecimal defaultPrice,
            boolean allowCustomPrice, boolean allowCustomDuration) {

        Service service = new Service(nextServiceId, name, defaultDurationTime, defaultPrice,
                allowCustomPrice, allowCustomDuration);

        services.put(nextServiceId, service);
        nextServiceId++;
        return service;
    }

    // Getter Methods
    public Customer getCustomerById(int id) {
        return customers.get(id);
    }

    public Employee getEmployeeById(int id) {
        return employees.get(id);
    }

    public Service getServiceById(int id) {
        return services.get(id);
    }

    public Appointment getAppointmentById(int id) {
        return appointments.get(id);
    }

    public void cancelAppointment(int appointmentId) {
        Appointment appointment = appointments.get(appointmentId);
        if (appointment == null) {
            throw new IllegalArgumentException("Böyle bir randevu bulunmuyor.");
        }
        appointment.cancelAppointment();

    }

    public Appointment bookAppointment(
            int customerId,
            int employeeId,
            LocalDateTime startDateTime,
            List<Integer> serviceIds) {
        Customer customer = customers.get(customerId);
        Employee employee = employees.get(employeeId);
        int totalDurationMinutes = 0;
        if (customer == null || employee == null) {
            throw new IllegalArgumentException("Çalışan yada müşteri kısmı boş olamaz.");
        }
        for (Integer serviceId : serviceIds) {
            if (services.get(serviceId) == null) {
                throw new IllegalArgumentException("Lütfen müşteriye yapılacak işlemleri kontrol edin.");
            }
            totalDurationMinutes += services.get(serviceId).getDefaultDurationTime();
        }

        LocalDateTime newEnd = startDateTime.plusMinutes(totalDurationMinutes);
        LocalTime appointmentStartTime = startDateTime.toLocalTime();
        LocalTime appointmentEndTime = newEnd.toLocalTime();

        for (Appointment appointment : appointments.values()) {
            if (appointment.getEmployee().getId() != employee.getId()) {
                continue;
            }
            if (!appointment.isActive()) {
                continue;
            }
            if (startDateTime.isBefore(appointment.getEndDateTime())
                    && newEnd.isAfter(appointment.getStartDateTime())) {
                throw new IllegalArgumentException("Bu saatler arasında randevu bulunmaktadır.");
            }

        }
        if (appointmentStartTime.isBefore(employee.getStartTime())) {
            throw new IllegalArgumentException(
                    "Çalışanın işe başlama saati uygun değildir. Lütfen başka bir randevu başlangıç saati seçin");
        }
        if (appointmentEndTime.isAfter(employee.getEndTime())) {
            throw new IllegalArgumentException("Çalışanın iş bitiş saatine uygun olmayan randevu alamazsınız.");
        }

        Appointment appointment = new Appointment(nextAppointmentId, customer, employee, startDateTime);
        for (Integer sid : serviceIds) {
            Service s = services.get(sid);
            AppointmentServiceItem item = new AppointmentServiceItem(s, s.getDefaultDurationTime(),
                    s.getDefaultPrice());
            appointment.addItem(item);
        }
        appointments.put(nextAppointmentId, appointment);
        nextAppointmentId++;
        return appointment;

    }

}