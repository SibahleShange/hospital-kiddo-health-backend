package za.ac.cput.Domain.user;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import za.ac.cput.Domain.contact.Address;
import za.ac.cput.Domain.contact.Contact;
import za.ac.cput.Domain.user.Child;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Parent extends User {

    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnoreProperties("parent")
//    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL)
//    @JsonIgnoreProperties({"parent", "medicalRecords"})
    private List<Child> children = new ArrayList<>();

    public Parent() {
    }

    public Parent(Builder builder) {
        this.userId = builder.userId;
        this.name = builder.name;
        this.surname = builder.surname;
        this.username = builder.username;
        this.password = builder.password;
        this.contact = builder.contact;
        this.address = builder.address;
        this.role = builder.role;
        this.children = builder.children;
    }

    public List<Child> getChildren() {
        return children;
    }

    @Override
    public String toString() {
        return "Parent{" +
                "userId=" + userId +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", username='" + username + '\'' +
                ", role=" + role +
                ", childrenCount=" + (children != null ? children.size() : 0) +
                '}';
    }

    public static class Builder {
        private long userId;
        private String name;
        private String surname;
        private String username;
        private String password;
        private Contact contact;
        private Address address;
        private Role role;
        private List<Child> children = new ArrayList<>();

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

        public Builder setChildren(List<Child> children) {
            this.children = children;
            return this;
        }

        public Builder setRole(Role role) {
            this.role = role;
            return this;
        }

        public Builder copy(Parent parent) {
            this.userId = parent.userId;
            this.name = parent.name;
            this.surname = parent.surname;
            this.username = parent.username;
            this.password = parent.password;
            this.contact = parent.contact;
            this.address = parent.address;
            this.role = parent.role;
            this.children = parent.children;
            return this;
        }

        public Parent build() {
            return new Parent(this);
        }
    }
}
