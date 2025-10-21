package za.ac.cput.Service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.ac.cput.Domain.medicalRecords.MedicalRecord;
import za.ac.cput.Domain.user.Child;
import za.ac.cput.Domain.user.Doctor;
import za.ac.cput.Repository.ChildRepository;
import za.ac.cput.Repository.DoctorRepository;
import za.ac.cput.Repository.MedicalRecordRepository;
import za.ac.cput.Service.IMedicalRecordService;

import java.util.List;

@Service
public class MedicalRecordService implements IMedicalRecordService {

    private final MedicalRecordRepository medicalRecordRepository;
    private final ChildRepository childRepository;
    private final DoctorRepository doctorRepository;

    @Autowired
    public MedicalRecordService(MedicalRecordRepository medicalRecordRepository,
                                ChildRepository childRepository,
                                DoctorRepository doctorRepository) {
        this.medicalRecordRepository = medicalRecordRepository;
        this.childRepository = childRepository;
        this.doctorRepository = doctorRepository;
    }

    @Override
    public MedicalRecord create(MedicalRecord medicalRecord) {
        return this.medicalRecordRepository.save(medicalRecord);
    }

    @Override
    public MedicalRecord read(Long id) {
        return this.medicalRecordRepository.findById(id).orElse(null);
    }

    @Override
    public MedicalRecord delete(Long id) {
        return this.medicalRecordRepository.findById(id).orElse(null);
    }

    @Override
    public MedicalRecord update(MedicalRecord medicalRecord) {
        return this.medicalRecordRepository.save(medicalRecord);
    }

    @Override
    public List<MedicalRecord> getAll() {
        return this.medicalRecordRepository.findAll();
    }
    public List<MedicalRecord> findByChildId(Long childId) {
            return medicalRecordRepository.findByChildChildId(childId);
         }
    public MedicalRecord createRecord(Long childId, Long doctorId, MedicalRecord recordData) {
        // Fetch the child that already exists in DB
        Child child = childRepository.findById(childId)
                .orElseThrow(() -> new RuntimeException("Child not found with ID: " + childId));

        // Fetch doctor
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found with ID: " + doctorId));

        // Build a new MedicalRecord (don’t use setters)
        MedicalRecord record = new MedicalRecord.Builder()
                .setRecordType(recordData.getRecordType())
                .setVisitDate(recordData.getVisitDate())
                .setDiagnosis(recordData.getDiagnosis())
                .setTreatment(recordData.getTreatment())
                .setPrescription(recordData.getPrescription())
                .setNotes(recordData.getNotes())
                .setHeight(recordData.getHeight())
                .setWeight(recordData.getWeight())
                .setTemperature(recordData.getTemperature())
                .setBloodPressure(recordData.getBloodPressure())
                .setSymptoms(recordData.getSymptoms())
                .setSeverity(recordData.getSeverity())
                .setPainLevel(recordData.getPainLevel())
                .setVaccineName(recordData.getVaccineName())
                .setVaccineBatch(recordData.getVaccineBatch())
                .setNextVaccineDate(recordData.getNextVaccineDate())
                .setHeadCircumference(recordData.getHeadCircumference())
                .setBmi(recordData.getBmi())
                .setChild(child)        // ✅ attach existing child
                .setDoctor(doctor)      // ✅ attach existing doctor
                .build();

        return medicalRecordRepository.save(record);
    }

}
