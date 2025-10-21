package za.ac.cput.Domain.medicalRecords;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import za.ac.cput.Domain.user.Child;
import za.ac.cput.Domain.user.Doctor;

import java.time.LocalDateTime;

@Entity
public class MedicalRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long recordId;

    @Enumerated(EnumType.STRING)
    private RecordType recordType;

    private LocalDateTime visitDate;
    private String diagnosis;
    private String treatment;
    private String prescription;
    private String notes;

    private Double height;
    private Double weight;
    private Double temperature;
    private String bloodPressure;

    private String symptoms;

    @Enumerated(EnumType.STRING)
    private Severity severity;

    private Integer painLevel;

    private String vaccineName;
    private String vaccineBatch;
    private LocalDateTime nextVaccineDate;

    private Double headCircumference;
    private Double bmi;

    @ManyToOne
    @JoinColumn(name = "child_id")
    @JsonIgnoreProperties({"medicalRecords", "appointments", "parent"})
    private Child child;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    @JsonIgnoreProperties({"appointments"})
    private Doctor doctor;

    public enum Severity {
        MILD, MODERATE, SEVERE, CRITICAL
    }

    public MedicalRecord() {
    }

    public MedicalRecord(Builder builder) {
        this.recordId = builder.recordId;
        this.recordType = builder.recordType;
        this.visitDate = builder.visitDate;
        this.diagnosis = builder.diagnosis;
        this.treatment = builder.treatment;
        this.prescription = builder.prescription;
        this.notes = builder.notes;
        this.height = builder.height;
        this.weight = builder.weight;
        this.temperature = builder.temperature;
        this.bloodPressure = builder.bloodPressure;
        this.symptoms = builder.symptoms;
        this.severity = builder.severity;
        this.painLevel = builder.painLevel;
        this.vaccineName = builder.vaccineName;
        this.vaccineBatch = builder.vaccineBatch;
        this.nextVaccineDate = builder.nextVaccineDate;
        this.headCircumference = builder.headCircumference;
        this.bmi = builder.bmi;
        this.child = builder.child;
        this.doctor = builder.doctor;
    }

    public Long getRecordId() {
        return recordId;
    }

    public RecordType getRecordType() {
        return recordType;
    }

    public LocalDateTime getVisitDate() {
        return visitDate;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public String getTreatment() {
        return treatment;
    }

    public String getPrescription() {
        return prescription;
    }

    public String getNotes() {
        return notes;
    }

    public Double getHeight() {
        return height;
    }

    public Double getWeight() {
        return weight;
    }

    public Double getTemperature() {
        return temperature;
    }

    public String getBloodPressure() {
        return bloodPressure;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public Severity getSeverity() {
        return severity;
    }

    public Integer getPainLevel() {
        return painLevel;
    }

    public String getVaccineName() {
        return vaccineName;
    }

    public String getVaccineBatch() {
        return vaccineBatch;
    }

    public LocalDateTime getNextVaccineDate() {
        return nextVaccineDate;
    }

    public Double getHeadCircumference() {
        return headCircumference;
    }

    public Double getBmi() {
        return bmi;
    }

    public Child getChild() {
        return child;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    @Override
    public String toString() {
        return "MedicalRecord{" +
                "recordId=" + recordId +
                ", recordType=" + recordType +
                ", visitDate=" + visitDate +
                ", diagnosis='" + diagnosis + '\'' +
                ", treatment='" + treatment + '\'' +
                '}';
    }

    public static class Builder {
        private Long recordId;
        private RecordType recordType;
        private LocalDateTime visitDate;
        private String diagnosis;
        private String treatment;
        private String prescription;
        private String notes;
        private Double height;
        private Double weight;
        private Double temperature;
        private String bloodPressure;
        private String symptoms;
        private Severity severity;
        private Integer painLevel;
        private String vaccineName;
        private String vaccineBatch;
        private LocalDateTime nextVaccineDate;
        private Double headCircumference;
        private Double bmi;
        private Child child;
        private Doctor doctor;

        public Builder setRecordId(Long recordId) {
            this.recordId = recordId;
            return this;
        }

        public Builder setRecordType(RecordType recordType) {
            this.recordType = recordType;
            return this;
        }

        public Builder setVisitDate(LocalDateTime visitDate) {
            this.visitDate = visitDate;
            return this;
        }

        public Builder setDiagnosis(String diagnosis) {
            this.diagnosis = diagnosis;
            return this;
        }

        public Builder setTreatment(String treatment) {
            this.treatment = treatment;
            return this;
        }

        public Builder setPrescription(String prescription) {
            this.prescription = prescription;
            return this;
        }

        public Builder setNotes(String notes) {
            this.notes = notes;
            return this;
        }

        public Builder setHeight(Double height) {
            this.height = height;
            return this;
        }

        public Builder setWeight(Double weight) {
            this.weight = weight;
            return this;
        }

        public Builder setTemperature(Double temperature) {
            this.temperature = temperature;
            return this;
        }

        public Builder setBloodPressure(String bloodPressure) {
            this.bloodPressure = bloodPressure;
            return this;
        }

        public Builder setSymptoms(String symptoms) {
            this.symptoms = symptoms;
            return this;
        }

        public Builder setSeverity(Severity severity) {
            this.severity = severity;
            return this;
        }

        public Builder setPainLevel(Integer painLevel) {
            this.painLevel = painLevel;
            return this;
        }

        public Builder setVaccineName(String vaccineName) {
            this.vaccineName = vaccineName;
            return this;
        }

        public Builder setVaccineBatch(String vaccineBatch) {
            this.vaccineBatch = vaccineBatch;
            return this;
        }

        public Builder setNextVaccineDate(LocalDateTime nextVaccineDate) {
            this.nextVaccineDate = nextVaccineDate;
            return this;
        }

        public Builder setHeadCircumference(Double headCircumference) {
            this.headCircumference = headCircumference;
            return this;
        }

        public Builder setBmi(Double bmi) {
            this.bmi = bmi;
            return this;
        }

        public Builder setChild(Child child) {
            this.child = child;
            return this;
        }

        public Builder setDoctor(Doctor doctor) {
            this.doctor = doctor;
            return this;
        }

        public Builder copy(MedicalRecord record) {
            this.recordId = record.recordId;
            this.recordType = record.recordType;
            this.visitDate = record.visitDate;
            this.diagnosis = record.diagnosis;
            this.treatment = record.treatment;
            this.prescription = record.prescription;
            this.notes = record.notes;
            this.height = record.height;
            this.weight = record.weight;
            this.temperature = record.temperature;
            this.bloodPressure = record.bloodPressure;
            this.symptoms = record.symptoms;
            this.severity = record.severity;
            this.painLevel = record.painLevel;
            this.vaccineName = record.vaccineName;
            this.vaccineBatch = record.vaccineBatch;
            this.nextVaccineDate = record.nextVaccineDate;
            this.headCircumference = record.headCircumference;
            this.bmi = record.bmi;
            this.child = record.child;
            this.doctor = record.doctor;
            return this;
        }

        public MedicalRecord build() {
            return new MedicalRecord(this);
        }
    }
}
