
package za.ac.cput.Domain.medicalRecords;

import jakarta.persistence.Entity;

//import lombok.*;
//@NoArgsConstructor
//@Getter
//@EqualsAndHashCode
//@ToString
//@AllArgsConstructor
//@Builder
//@Setter

@Entity
@Deprecated
public class GrowthCheckRecord extends MedicalRecord{
    private Double headCircumference;
    private Double bmi;


}
