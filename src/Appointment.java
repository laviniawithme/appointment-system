import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Appointment {
	private final int id;
	private final Customer customer;
	private final Employee employee;
	private final LocalDateTime startDateTime;
	private final List<AppointmentServiceItem> items;
	private int totalDurationMinutes;
	private boolean isActive;

	public Appointment(int id, Customer customer, Employee employee, LocalDateTime startDateTime) {
		if (id <= 0) {
			throw new IllegalArgumentException("Randevu ID 0'dan büyük olmalıdır.");
		}
		this.id = id;
		if (customer == null) {
			throw new IllegalArgumentException("Müşteri kısmı boş olamaz.");
		}
		this.customer = customer;

		if (employee == null) {
			throw new IllegalArgumentException("Çalışan kısmı boş olamaz.");

		}
		this.employee = employee;

		if (startDateTime == null) {
			throw new IllegalArgumentException("Başlangıç zamanı boş olamaz.");
		}
		this.startDateTime = startDateTime;
		this.items = new ArrayList<>();
		this.totalDurationMinutes = 0;
		this.isActive = true;

	}

	// Getter Methods
	public int getId() {
		return id;
	}

	public Customer getCustomer() {
		return customer;
	}

	public Employee getEmployee() {
		return employee;
	}

	public LocalDateTime getStartDateTime() {
		return startDateTime;
	}

	public List<AppointmentServiceItem> getItems() {
		return Collections.unmodifiableList(items);
	}

	public int getTotalDurationMinutes() {
		return totalDurationMinutes;
	}

	public boolean isActive() {
		return isActive;
	}

	public LocalDateTime getEndDateTime() {
		return startDateTime.plusMinutes(totalDurationMinutes);
	}

	public void addItem(AppointmentServiceItem serviceItem) {
		if (serviceItem == null) {
			throw new IllegalArgumentException("Ekleyeceğiniz hizmet boş olamaz.");
		}
		if (this.isActive == false) {
			throw new IllegalArgumentException("İptal edilmiş randevuya hizmet eklenemez.");
		}
		items.add(serviceItem);
		totalDurationMinutes += serviceItem.getDuration();
	}

	public void cancelAppointment() {
		this.isActive = false;
	}

	@Override
	public String toString() {
		return "[" + this.getId() + "]" + "Customer:  " + "[" + customer.getName() + "]," + "Employee:  " + "["
				+ employee.getName() + "],"
				+ "Start:  " + "[" + this.getStartDateTime() + "]," + "Duration:  " + "["
				+ this.getTotalDurationMinutes() + "]";

	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}

		if (o == null || getClass() != o.getClass()) {
			return false;
		}

		Appointment appointment = (Appointment) o;
		return id == appointment.getId();

	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

}
