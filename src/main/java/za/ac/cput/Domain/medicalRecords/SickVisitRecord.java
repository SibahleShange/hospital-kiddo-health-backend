package za.ac.cput.Domain.medicalRecords;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;
//@NoArgsConstructor
//@Getter
//@EqualsAndHashCode
//@ToString
//@AllArgsConstructor
//@Builder
//@Setter

@Entity
@Deprecated
public class SickVisitRecord extends MedicalRecord {
    private String symptoms;

    @Enumerated(EnumType.STRING)
    private Severity severity;

    private Integer painLevel;

    public enum Severity { MILD, MODERATE, SEVERE, CRITICAL }
}
