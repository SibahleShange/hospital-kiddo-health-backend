package za.ac.cput.Domain.appointment;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import za.ac.cput.Domain.user.Child;
import za.ac.cput.Domain.user.Doctor;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long appointmentId;
    private LocalDate appointmentDate;
    private LocalTime timeSlot;
    private String note;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AppointmentStatus status;

    @ManyToOne
    @JoinColumn(name = "child_id")
    @JsonIgnoreProperties({"appointments", "medicalRecords", "parent"})
    private Child child;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    @JsonIgnoreProperties({"appointments"})
    private Doctor doctor;

    public Appointment() {
        this.status = AppointmentStatus.SCHEDULED;
    }

    public Appointment(Builder builder) {
        this.appointmentId = builder.appointmentId;
        this.appointmentDate = builder.appointmentDate;
        this.timeSlot = builder.timeSlot;
        this.note = builder.note;
        this.status = builder.status;
        this.doctor = builder.doctor;
        this.child = builder.child;
    }

    public Long getAppointmentId() {
        return appointmentId;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public LocalTime getTimeSlot() {
        return timeSlot;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public String getNote() {
        return note;
    }

    public Child getChild() {
        return child;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "appointmentId=" + appointmentId +
                ", appointmentDate=" + appointmentDate +
                ", timeSlot=" + timeSlot +
                ", note='" + note + '\'' +
                ", status=" + status +
                '}';
    }

    public static class Builder {
        private Long appointmentId;
        private LocalDate appointmentDate;
        private LocalTime timeSlot;
        private String note;
        private AppointmentStatus status;
        private Doctor doctor;
        private Child child;

        public Builder setAppointmentId(Long appointmentId) {
            this.appointmentId = appointmentId;
            return this;
        }

        public Builder setAppointmentDate(LocalDate appointmentDate) {
            this.appointmentDate = appointmentDate;
            return this;
        }

        public Builder setTimeSlot(LocalTime timeSlot) {
            this.timeSlot = timeSlot;
            return this;
        }

        public Builder setNote(String note) {
            this.note = note;
            return this;
        }

        public Builder setStatus(AppointmentStatus status) {
            this.status = status;
            return this;
        }

        public Builder setDoctor(Doctor doctor) {
            this.doctor = doctor;
            return this;
        }

        public Builder setChild(Child child) {
            this.child = child;
            return this;
        }

        public Builder copy(Appointment appointment) {
            this.appointmentId = appointment.appointmentId;
            this.appointmentDate = appointment.appointmentDate;
            this.timeSlot = appointment.timeSlot;
            this.note = appointment.note;
            this.status = appointment.status;
            this.doctor = appointment.doctor;
            this.child = appointment.child;
            return this;
        }

        public Appointment build() {
            return new Appointment(this);
        }
    }
}
