package za.ac.cput.Domain.user;

import jakarta.persistence.Entity;
import za.ac.cput.Domain.contact.Address;
import za.ac.cput.Domain.contact.Contact;

@Entity
public class Doctor extends User {
    private String specialization;
    private String licenseNumber;
    private String hospital;

    public Doctor() {
        super();
    }

    public Doctor(Builder builder) {
        this.specialization = builder.specialization;
        this.licenseNumber = builder.licenseNumber;
        this.hospital = builder.hospital;
        this.userId = builder.userId;
        this.name = builder.name;
        this.surname = builder.surname;
        this.username = builder.username;
        this.password = builder.password;
        this.address = builder.address;
        this.contact = builder.contact;
        this.role = builder.role;
    }

    public String getSpecialization() {
        return specialization;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public String getHospital() {
        return hospital;
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "specialization='" + specialization + '\'' +
                ", licenseNumber='" + licenseNumber + '\'' +
                ", hospital='" + hospital + '\'' +
                ", role=" + role +
                ", userId=" + userId +
                ", surname='" + surname + '\'' +
                ", name='" + name + '\'' +
                ", username='" + username + '\'' +
                '}';
    }

    public static class Builder {
        private String specialization;
        private String licenseNumber;
        private String hospital;
        private long userId;
        private String name;
        private String surname;
        private String username;
        private String password;
        private Contact contact;
        private Address address;
        private Role role;

        public Builder setSpecialization(String specialization) {
            this.specialization = specialization;
            return this;
        }

        public Builder setLicenseNumber(String licenseNumber) {
            this.licenseNumber = licenseNumber;
            return this;
        }

        public Builder setHospital(String hospital) {
            this.hospital = hospital;
            return this;
        }

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setUserId(long userId) {
            this.userId = userId;
            return this;
        }

        public Builder setSurname(String surname) {
            this.surname = surname;
            return this;
        }

        public Builder setUsername(String username) {
            this.username = username;
            return this;
        }

        public Builder setPassword(String password) {
            this.password = password;
            return this;
        }

        public Builder setContact(Contact contact) {
            this.contact = contact;
            return this;
        }

        public Builder setAddress(Address address) {
            this.address = address;
            return this;
        }

        public Builder setRole(Role role) {
            this.role = role;
            return this;
        }

        public Builder copy(Doctor doctor) {
            this.specialization = doctor.specialization;
            this.licenseNumber = doctor.licenseNumber;
            this.hospital = doctor.hospital;
            this.userId = doctor.userId;
            this.name = doctor.name;
            this.surname = doctor.surname;
            this.username = doctor.username;
            this.password = doctor.password;
            this.contact = doctor.contact;
            this.address = doctor.address;
            this.role = doctor.role;
            return this;
        }

        public Doctor build() {
            return new Doctor(this);
        }
    }
}
