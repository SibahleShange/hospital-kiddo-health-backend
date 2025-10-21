package za.ac.cput.Domain.medicalRecords;

import jakarta.persistence.Entity;

import java.time.LocalDateTime;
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
public class VaccinationRecord extends MedicalRecord {
    private String vaccineName;
    private String vaccineBatch;
    private LocalDateTime nextVaccineDate;
}
