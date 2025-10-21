package za.ac.cput.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.Domain.medicalRecords.MedicalRecord;
import za.ac.cput.Domain.user.Child;
import za.ac.cput.Repository.ChildRepository;
import za.ac.cput.Service.impl.MedicalRecordService;


import java.util.List;

@RestController
@RequestMapping("/medical")
@CrossOrigin(origins = "http://localhost:3000")
public class MedicalRecordController {
    private MedicalRecordService medicalRecordService;

    private ChildRepository childRepository;
@Autowired
    public MedicalRecordController(MedicalRecordService medicalRecordService, ChildRepository childRepository) {
        this.medicalRecordService = medicalRecordService;
        this.childRepository = childRepository;
    }

    @PostMapping("/create")
    public MedicalRecord create(@RequestBody MedicalRecord medicalRecord) {
        System.out.println("=== CREATING MEDICAL RECORD ===");

        if (medicalRecord.getChild() == null || medicalRecord.getDoctor() == null) {
            throw new RuntimeException("Child or Doctor cannot be null in the request");
        }

        Long childId = medicalRecord.getChild().getChildId();
        Long doctorId = medicalRecord.getDoctor().getUserId(); // make sure your Doctor entity has getDoctorId()

        MedicalRecord saved = medicalRecordService.createRecord(childId, doctorId, medicalRecord);

        System.out.println("Saved record ID: " + saved.getRecordId());
        System.out.println("Saved record child: " + (saved.getChild() != null ? saved.getChild().getName() : "null"));
        System.out.println("Saved record doctor: " + (saved.getDoctor() != null ? saved.getDoctor().getName() : "null"));

        System.out.println("=== RECORD CREATED ===");
        return saved;
    }

    @GetMapping("/read/{medicalRecordID}")
    public MedicalRecord read(@PathVariable Long medicalRecordID) {
        return medicalRecordService.read(medicalRecordID);
    }

    @PutMapping("/update")
    public MedicalRecord update(@RequestBody MedicalRecord medicalRecord) {
        return medicalRecordService.update(medicalRecord);
    }

//    @DeleteMapping("/delete/{medicalRecordID}")
//    public void delete(@PathVariable Long medicalRecordID) {
//        return

    @GetMapping("/getAll")
    public List<MedicalRecord> getAll(){
        return medicalRecordService.getAll();
    }
    // Add this endpoint to get records by child ID
    @GetMapping("/child/{childId}")
    public List<MedicalRecord> getRecordsByChildId(@PathVariable Long childId) {
        System.out.println("=== FETCHING RECORDS FOR CHILD " + childId + " ===");

        List<MedicalRecord> records = medicalRecordService.findByChildId(childId);
        System.out.println("Found " + records.size() + " records");

        for (MedicalRecord record : records) {
            System.out.println("Record " + record.getRecordId() + " - Child: " +
                    (record.getChild() != null ? record.getChild().getName() : "null"));
        }

        System.out.println("=== END FETCH ===");
        return records;
    }

}
