import java.time.LocalTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Employee {

    private final int id;
    private String name;
    private LocalTime startTime;
    private LocalTime endTime;
    private final Map<Integer, Service> services = new HashMap<>();

    public Employee(int id, String name, LocalTime startTime, LocalTime endTime) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID 0 veya negatif olamaz.");
        }
        this.id = id;

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Lütfen geçerli bir isim giriniz.");
        }
        this.name = normalizeName(name);

        if (startTime == null || endTime == null) {
            throw new IllegalArgumentException("Lütfen geçerli başlangıç ve bitiş saatleri girin.");
        }
        if (!startTime.isBefore(endTime)) {
            throw new IllegalArgumentException("Başlangıç saati bitişten önce olmalıdır.");
        }

        this.startTime = startTime;
        this.endTime = endTime;

    }

    private String normalizeName(String raw) {

        if (raw == null) {
            return null;
        }

        raw = raw.trim();
        if (raw.isEmpty())
            return raw;

        String[] parts = raw.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String p : parts) {
            String first = p.substring(0, 1).toUpperCase();
            String rest = p.substring(1).toLowerCase();
            if (sb.length() > 0)
                sb.append(" ");
            sb.append(first).append(rest);
        }
        return sb.toString();
    }

    public Map<Integer, Service> getServices() {
        return Collections.unmodifiableMap(services);
    }

    public void addService(Service s) {
        if (s == null)
            throw new IllegalArgumentException("Servis null olamaz.");

        services.put(s.getId(), s);
    }

    public void removeServiceById(int id) {
        services.remove(id);
    }

    public boolean canDoService(int serviceId) {
        return services.containsKey(serviceId);
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Lütfen geçerli bir isim giriniz.");
        }

        this.name = normalizeName(name);
    }

    public void setWorkingHours(LocalTime startTime, LocalTime endTime) {
        if (startTime == null || endTime == null) {
            throw new IllegalArgumentException("Lütfen geçerli bir saat giriniz.");
        }
        if (!startTime.isBefore(endTime)) {
            throw new IllegalArgumentException("Başlangıç saati bitişten önce olmalıdır.");
        }
        this.startTime = startTime;
        this.endTime = endTime;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + name + " (" + startTime + " - " + endTime + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Employee employee = (Employee) o;
        return id == employee.id; // Sadece ID
    }

    @Override
    public int hashCode() {
        return Objects.hash(id); // Sadece ID
    }
}
