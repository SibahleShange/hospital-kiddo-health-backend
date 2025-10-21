package za.ac.cput.Domain.user;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import za.ac.cput.Domain.appointment.Appointment;
import za.ac.cput.Domain.medicalRecords.MedicalRecord;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Child {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long childId;
    private String identityNumber;
    private String name;
    private String surname;
    private int age;
    private String gender;
    private LocalDate dateOfBirth;
    private String profilePictureUrl;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "parent_id")
    @JsonIgnoreProperties({"children"})
    private Parent parent;

    @OneToMany(mappedBy = "child", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties({"child"})
    private List<MedicalRecord> medicalRecords = new ArrayList<>();

    @OneToMany(mappedBy = "child", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties({"child", "doctor"})
    private List<Appointment> appointments = new ArrayList<>();

    public Child() {
    }

    public Child(Builder builder) {
        this.childId = builder.childId;
        this.identityNumber = builder.identityNumber;
        this.name = builder.name;
        this.surname = builder.surname;
        this.age = builder.age;
        this.gender = builder.gender;
        this.dateOfBirth = builder.dateOfBirth;
        this.profilePictureUrl = builder.profilePictureUrl;
        this.parent = builder.parent;
        this.medicalRecords = builder.medicalRecords;
        this.appointments = builder.appointments;
    }

    public Long getChildId() {
        return childId;
    }

    public String getIdentityNumber() {
        return identityNumber;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public String getProfilePictureUrl() {
        return profilePictureUrl;
    }

    public Parent getParent() {
        return parent;
    }

    public List<MedicalRecord> getMedicalRecords() {
        return medicalRecords;
    }

    public List<Appointment> getAppointments() {
        return appointments;
    }

    @Override
    public String toString() {
        return "Child{" +
                "childId=" + childId +
                ", identityNumber='" + identityNumber + '\'' +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                ", profilePictureUrl='" + profilePictureUrl + '\'' +
                '}';
    }

    public static class Builder {
        private Long childId;
        private String identityNumber;
        private String name;
        private String surname;
        private int age;
        private String gender;
        private LocalDate dateOfBirth;
        private Parent parent;
        private List<MedicalRecord> medicalRecords = new ArrayList<>();
        private List<Appointment> appointments = new ArrayList<>();
        private String profilePictureUrl;

        public Builder setChildId(Long childId) {
            this.childId = childId;
            return this;
        }

        public Builder setIdentityNumber(String identityNumber) {
            this.identityNumber = identityNumber;
            return this;
        }

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setSurname(String surname) {
            this.surname = surname;
            return this;
        }

        public Builder setAge(int age) {
            this.age = age;
            return this;
        }

        public Builder setGender(String gender) {
            this.gender = gender;
            return this;
        }

        public Builder setDateOfBirth(LocalDate dateOfBirth) {
            this.dateOfBirth = dateOfBirth;
            return this;
        }

        public Builder setParent(Parent parent) {
            this.parent = parent;
            return this;
        }

        public Builder setMedicalRecords(List<MedicalRecord> medicalRecords) {
            this.medicalRecords = medicalRecords;
            return this;
        }

        public Builder setAppointments(List<Appointment> appointments) {
            this.appointments = appointments;
            return this;
        }

        public Builder setProfilePictureUrl(String profilePictureUrl) {
            this.profilePictureUrl = profilePictureUrl;
            return this;
        }

        public Builder copy(Child child) {
            this.childId = child.getChildId();
            this.identityNumber = child.getIdentityNumber();
            this.name = child.getName();
            this.surname = child.getSurname();
            this.age = child.getAge();
            this.gender = child.getGender();
            this.dateOfBirth = child.getDateOfBirth();
            this.parent = child.getParent();
            this.medicalRecords = child.getMedicalRecords();
            this.appointments = child.getAppointments();
            this.profilePictureUrl = child.getProfilePictureUrl();
            return this;
        }

        public Child build() {
            return new Child(this);
        }
    }
}
