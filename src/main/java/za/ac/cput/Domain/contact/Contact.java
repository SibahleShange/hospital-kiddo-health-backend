package za.ac.cput.Domain.contact;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import za.ac.cput.Domain.user.User;

@Entity
public class Contact {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int contactId;
    @Column(unique = true)
    private String cellphone;
    @Column(unique = true)
    private String email;

//    @OneToOne(mappedBy = "contact")
//    @JsonIgnoreProperties({"contact", "address"})
//    private User user;

    public Contact() {
    }

    private Contact(Builder builder) {
        this.contactId = builder.contactId;
        this.cellphone = builder.cellphone;
        this.email = builder.email;
//        this.user = builder.user;
    }

    public int getContactId() {
        return contactId;
    }

    public String getCellphone() {
        return cellphone;
    }

    public String getEmail() {
        return email;
    }

//    public User getUser() {
//        return user;
//    }

    @Override
    public String toString() {
        return "Contact{" +
                "contactId=" + contactId +
                ", cellphone='" + cellphone + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    public static class Builder {
        private int contactId;
        private String cellphone;
        private String email;
//        private User user;

        public Builder setContactId(int contactId) {
            this.contactId = contactId;
            return this;
        }

        public Builder setCellphone(String cellphone) {
            this.cellphone = cellphone;
            return this;
        }

        public Builder setEmail(String email) {
            this.email = email;
            return this;
        }
//
//        public Builder setUser(User user) {
//            this.user = user;
//            return this;
//        }

        public Builder copy(Contact contact) {
            this.contactId = contact.contactId;
            this.cellphone = contact.cellphone;
            this.email = contact.email;
//            this.user = contact.user;
            return this;
        }

        public Contact build() {
            return new Contact(this);
        }
    }
}
