package za.ac.cput.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import za.ac.cput.Domain.medicalRecords.MedicalRecord;
import za.ac.cput.Domain.medicalRecords.RecordType;

import java.util.List;
@Repository
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Long> {
    List<MedicalRecord> findByChildChildId(Long childId);
    List<MedicalRecord> findByDoctorUserId(Long doctorId);
    List<MedicalRecord> findByRecordType(RecordType recordType);
}
